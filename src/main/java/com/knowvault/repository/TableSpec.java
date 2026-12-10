package com.knowvault.repository;
import java.util.*;
public record TableSpec(String table, Set<String> fields, Set<String> required, Set<String> sorts, String searchColumns) {
    private static final Map<String,TableSpec> SPECS = new HashMap<>();
    static {
        add("subjects","name,color","name","name,created_at","name");
        add("collections","name,description","name","name,created_at","name,description");
        add("categories","name","name","name","name");
        add("resources","subject_id,collection_id,category_id,title,description,url,kind,favorite,progress","title","title,created_at,updated_at,category_id","title,description,url");
        add("notes","subject_id,category_id,title,content,pinned","title,content","title,created_at,updated_at","title,content");
        add("study_tasks","subject_id,title,details,priority,due_at,completed,completed_at","title","title,priority,due_at,created_at","title,details");
        add("flashcards","subject_id,question,answer","question,answer","created_at,question","question,answer");
        add("quiz_questions","subject_id,question,option_a,option_b,option_c,option_d,correct_option","question,option_a,option_b,option_c,option_d,correct_option","created_at,question","question");
        add("quiz_attempts","question_id,chosen_option,correct","question_id,chosen_option,correct","attempted_at","chosen_option");
        add("activity_logs","action,item_type,item_id,detail","action","created_at","action,detail");
    }
    private static void add(String table,String fields,String required,String sorts,String search) {
        SPECS.put(table,new TableSpec(table,new LinkedHashSet<>(Arrays.asList(fields.split(","))),new HashSet<>(Arrays.asList(required.split(","))),new HashSet<>(Arrays.asList(sorts.split(","))),search));
    }
    public static TableSpec of(String table) { return SPECS.get(table); }
    public static Set<String> publicTables() { return Set.of("subjects","collections","categories","resources","notes","study_tasks","flashcards","quiz_questions","quiz_attempts"); }
}
