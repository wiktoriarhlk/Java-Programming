package i2jp.oop;

import i2jp.oop.Group;
import java.util.*;

public class GroupRepository {
    private final Map<String, Group> groups = new LinkedHashMap<>();

    public void add(Group g) { groups.put(g.getName(), g); }
    public Group findByName(String name) { return groups.get(name); }
    public Collection<Group> getAll() { return groups.values(); }
    public boolean contains(String name) { return groups.containsKey(name); }
    public boolean isEmpty() { return groups.isEmpty(); }
}