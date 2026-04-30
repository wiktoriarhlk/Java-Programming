// File: src/i2jp/oop/GroupRegistry.java
// Author: Tomasz Orzechowski (Introduction to Java Programming - Lab. 5)
// Description:
//   A static utility class that manages the global mapping between
//   students (identified by their Person ID) and group names.
//   It ensures that each student can belong to only one group at a time.

package i2jp.oop;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GroupRegistry {
    private static final Logger log = LogManager.getLogger(GroupRegistry.class);

    // Maps student/person ID → group name
    private static final Map<String, String> REG = new HashMap<>();

    /** Checks whether the student is already assigned to any group. */
    public static boolean isAssigned(String personId) {
        return REG.containsKey(personId);
    }

    /** Returns the name of the group the student currently belongs to, or null if none. */
    public static String assignedGroup(String personId) {
        return REG.get(personId);
    }

    /** Registers a student as belonging to a given group. */
    public static void assign(String personId, String groupName) {
        REG.put(personId, groupName);
        log.info("Assigned personId={} to group={}", personId, groupName);
    }

    /** Removes a student from the registry, freeing their assignment. */
    public static void unassign(String personId) {
        if (REG.remove(personId) != null) {
            log.debug("Unassigned personId={} from registry", personId);
        } else {
            log.warn("Attempt to unassign non-registered personId={}", personId);
        }
    }
}
