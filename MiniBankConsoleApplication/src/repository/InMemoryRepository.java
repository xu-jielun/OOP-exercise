package repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class InMemoryRepository<T> implements IRepository<T> {
    private final Map<String, T> items = new LinkedHashMap<>();
    private final Function<T, String> idOf;

    public InMemoryRepository(Function<T, String> idOf){
        this.idOf = idOf;
    }

    @Override
    public void add(T item){
        items.put(idOf.apply(item), item);
    }

    @Override
    public T findById(String id){
        return items.get(id);
    }

    @Override
    public List<T> findAll(){
        return new ArrayList<>(items.values());
    }

    @Override
    public boolean remove(String id){
        return items.remove(id) != null;
    }
}
