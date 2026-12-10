package com.knowvault.service;

import com.knowvault.database.Database;
import com.knowvault.model.*;
import com.knowvault.repository.JdbcDao;
import com.knowvault.util.IdIndex;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.*;

public class LabService {
    private final Database db; private final long userId;
    public LabService(Database db,long userId){this.db=db;this.userId=userId;}
    public Object run(String lab) throws Exception {
        return switch(lab) {
            case "collections" -> collections();case "threads" -> threads();case "sync" -> sync();
            case "producer" -> producer();case "executor" -> executor();case "jdbc" -> jdbc();
            case "streams" -> new AnalyticsService(db,userId).streamLab();case "files" -> files();
            default -> throw new IllegalArgumentException("Unknown lab");
        };
    }
    private Map<String,Object> collections() throws SQLException {
        ArrayList<Map<String,Object>> resources=new ArrayList<>(new JdbcDao(db,"resources",userId).all("","title"));
        HashSet<String> uniqueTitles=new HashSet<>();HashMap<Long,Map<String,Object>> byId=new HashMap<>();
        LinkedHashMap<String,Integer> insertionOrder=new LinkedHashMap<>();TreeMap<String,Integer> alphabetic=new TreeMap<>();
        for(Map<String,Object> r:resources){String title=String.valueOf(r.get("title"));uniqueTitles.add(title);byId.put(((Number)r.get("id")).longValue(),r);insertionOrder.put(title,((Number)r.get("progress")).intValue());alphabetic.put(title,((Number)r.get("progress")).intValue());}
        LinkedList<String> history=new LinkedList<>(insertionOrder.keySet());Deque<String> recent=new ArrayDeque<>(history);Queue<String> fifo=new LinkedList<>(history);
        Iterator<String> iterator=history.iterator();if(iterator.hasNext())iterator.next();ListIterator<String> reverse=history.listIterator(history.size());
        List<String> backwards=new ArrayList<>();while(reverse.hasPrevious())backwards.add(reverse.previous());
        TreeSet<String> sortedUnique=new TreeSet<>(uniqueTitles);LinkedHashSet<String> orderedUnique=new LinkedHashSet<>(history);
        List<KnowledgeItem> items=new ArrayList<>();for(Map<String,Object> r:resources)items.add(new Resource(((Number)r.get("id")).longValue(),String.valueOf(r.get("title")),String.valueOf(r.get("description")),String.valueOf(r.get("url"))));
        Collections.sort(items);items.sort(Comparator.comparing(KnowledgeItem::summary));
        IdIndex<KnowledgeItem> index=IdIndex.from(items);
        Map<String,Object> out=new LinkedHashMap<>();out.put("arrayListSize",resources.size());out.put("hashSetUniqueTitles",uniqueTitles.size());out.put("hashMapIds",byId.keySet());out.put("genericIndexFirst",items.isEmpty()?"none":index.find(items.getFirst().id()).map(KnowledgeItem::title).orElse("none"));out.put("linkedHashMap",insertionOrder);out.put("treeMap",alphabetic);out.put("treeSet",sortedUnique);out.put("linkedHashSet",orderedUnique);out.put("dequeHead",recent.peekFirst());out.put("queueHead",fifo.peek());out.put("reverseListIterator",backwards);out.put("comparatorSortedTitles",items.stream().map(KnowledgeItem::title).toList());return out;
    }
    private Map<String,Object> threads() throws InterruptedException {
        List<String> trace=Collections.synchronizedList(new ArrayList<>());
        class LabThread extends Thread { LabThread(){super("lab-worker");} @Override public void run(){trace.add("Thread subclass entered run() on "+getName());try{Thread.sleep(80);}catch(InterruptedException e){trace.add("Interrupted while sleeping");interrupt();}} }
        Thread worker=new LabThread();
        trace.add("before start: "+worker.getState());worker.setPriority(Thread.NORM_PRIORITY+1);worker.start();trace.add("after start: "+worker.getState());Thread.sleep(20);trace.add("during sleep: "+worker.getState());worker.interrupt();worker.join(500);trace.add("after join: "+worker.getState());
        Thread daemon=new Thread(()->trace.add("Runnable daemon heartbeat"),"lab-daemon");daemon.setDaemon(true);daemon.start();daemon.join(100);
        StringBuffer report=new StringBuffer();for(String line:trace)report.append(line).append("\n");
        return Map.of("trace",trace,"stringBufferReport",report.toString(),"priority",worker.getPriority(),"daemon",daemon.isDaemon(),"note","Calling run() directly would execute on the caller; start() creates a new thread.");
    }
    private static final class Counter {private int value;public synchronized void increment(){value++;} public int value(){synchronized(this){return value;}}}
    private Map<String,Object> sync() throws InterruptedException {
        Counter counter=new Counter();int[] unsafe={0};List<Thread> workers=new ArrayList<>();for(int i=0;i<4;i++){Thread t=new Thread(()->{for(int j=0;j<250;j++){int snapshot=unsafe[0];Thread.yield();unsafe[0]=snapshot+1;counter.increment();}});workers.add(t);t.start();}for(Thread t:workers)t.join();
        return Map.of("expected",1000,"unsafeActual",unsafe[0],"actual",counter.value(),"explanation","The unsafe read/write can lose updates. A synchronized method makes each increment atomic. A synchronized block protects the read. Locks are acquired in one order to avoid deadlock.");
    }
    private static final class Buffer {private final Deque<Integer> q=new ArrayDeque<>();private boolean closed;
        public synchronized void put(int value) throws InterruptedException {while(q.size()==2)wait();q.addLast(value);notifyAll();}
        public synchronized Integer take() throws InterruptedException {while(q.isEmpty()&&!closed)wait();if(q.isEmpty())return null;int v=q.removeFirst();notify();return v;}
        public synchronized void close(){closed=true;notifyAll();}
    }
    private Map<String,Object> producer() throws InterruptedException {
        Buffer buffer=new Buffer();List<Integer> consumed=Collections.synchronizedList(new ArrayList<>());
        Thread producer=new Thread(()->{try{for(int i=1;i<=5;i++)buffer.put(i);}catch(InterruptedException e){Thread.currentThread().interrupt();}finally{buffer.close();}});
        Thread consumer=new Thread(()->{try{Integer v;while((v=buffer.take())!=null)consumed.add(v);}catch(InterruptedException e){Thread.currentThread().interrupt();}});
        producer.start();consumer.start();producer.join(1000);consumer.join(1000);return Map.of("produced",List.of(1,2,3,4,5),"consumed",consumed,"coordination","wait() releases the monitor; notifyAll() wakes waiting producers/consumers.");
    }
    private Map<String,Object> executor() throws Exception {
        ExecutorService pool=Executors.newFixedThreadPool(3);ScheduledExecutorService scheduler=Executors.newSingleThreadScheduledExecutor();
        try {List<Callable<Integer>> work=new ArrayList<>();for(int i=1;i<=5;i++){final int n=i;work.add(()->n*n);}List<Future<Integer>> futures=pool.invokeAll(work);List<Integer> values=new ArrayList<>();for(Future<Integer> f:futures)values.add(f.get());Future<String> delayed=scheduler.schedule(()->"scheduled reminder checked",20,TimeUnit.MILLISECONDS);return Map.of("squares",values,"scheduled",delayed.get(),"poolSize",3);}
        finally {pool.shutdown();scheduler.shutdown();pool.awaitTermination(1,TimeUnit.SECONDS);}
    }
    private Map<String,Object> jdbc() throws SQLException {return Map.of("connection",db.metadata(),"sampleRows",new JdbcDao(db,"subjects",userId).all("","name").size(),"operations","DriverManager → Connection → PreparedStatement → ResultSet; create/update run in transactions with rollback on failure.");}
    private Map<String,Object> files() throws Exception {
        FileService files=new FileService(db,userId);String csv=files.exportCsv("resources");String txt=files.exportTxt("notes");
        return Map.of("resourceCsvLines",csv.isBlank()?0:csv.lines().count(),"notesTxtCharacters",txt.length(),"preview",csv.lines().limit(3).toList(),"operations","BufferedReader and BufferedWriter handle CSV; FileReader/FileWriter and byte streams support saved reports.");
    }
}
