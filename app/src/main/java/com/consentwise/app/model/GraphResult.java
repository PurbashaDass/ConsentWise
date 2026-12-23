package com.consentwise.app.model;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Shared model owned by Member 2 holding confirmed directed adjacency lists
 * and observation status metadata.
 */
public class GraphResult {
    private final Map<String, Set<String>> outgoing;
    private final Map<String, Set<String>> incoming;
    private final Map<String, VisibilityStatus> observationStatuses;
    private final Map<String, Integer> inDegree;
    private final Map<String, Integer> outDegree;

    public GraphResult(Map<String, Set<String>> outgoing,
                       Map<String, Set<String>> incoming,
                       Map<String, VisibilityStatus> observationStatuses) {
        this.outgoing = outgoing == null ? new HashMap<>() : outgoing;
        this.incoming = incoming == null ? new HashMap<>() : incoming;
        this.observationStatuses = observationStatuses == null ? new HashMap<>() : observationStatuses;
        this.inDegree = new HashMap<>();
        this.outDegree = new HashMap<>();

        for (Map.Entry<String, Set<String>> entry : this.outgoing.entrySet()) {
            this.outDegree.put(entry.getKey(), entry.getValue().size());
        }
        for (Map.Entry<String, Set<String>> entry : this.incoming.entrySet()) {
            this.inDegree.put(entry.getKey(), entry.getValue().size());
        }
    }

    public Map<String, Set<String>> getOutgoing() { return outgoing; }
    public Map<String, Set<String>> getIncoming() { return incoming; }
    public Map<String, VisibilityStatus> getObservationStatuses() { return observationStatuses; }

    public Set<String> getOutgoingFor(String pkg) {
        Set<String> res = outgoing.get(pkg);
        return res == null ? Collections.emptySet() : Collections.unmodifiableSet(new HashSet<>(res));
    }

    public Set<String> getIncomingFor(String pkg) {
        Set<String> res = incoming.get(pkg);
        return res == null ? Collections.emptySet() : Collections.unmodifiableSet(new HashSet<>(res));
    }

    public int getOutDegree(String pkg) {
        Integer count = outDegree.get(pkg);
        return count == null ? 0 : count;
    }

    public int getInDegree(String pkg) {
        Integer count = inDegree.get(pkg);
        return count == null ? 0 : count;
    }

    public static String pairKey(String sourcePackage, String targetPackage) {
        return sourcePackage + "->" + targetPackage;
    }
}
