package com.knowvault.util;
import com.knowvault.model.Identifiable;
import java.util.*;
public class IdIndex<T extends Identifiable> {
    private final Map<Long,T> items=new HashMap<>();
    public void add(T item){items.put(item.id(),item);}
    public Optional<T> find(long id){return Optional.ofNullable(items.get(id));}
    public static <T extends Identifiable> IdIndex<T> from(Collection<T> source){IdIndex<T> index=new IdIndex<>();source.forEach(index::add);return index;}
}
