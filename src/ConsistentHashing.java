import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class ConsistentHashing {

    private final int numReplicas; // virtual node of the server
    private final TreeMap<Long, String> ring;//Hash ring
    private final Set<String> servers;

    public ConsistentHashing(int numReplicas, List<String> servers){
        this.numReplicas = numReplicas;
        this.ring = new TreeMap<>();
        this.servers = new HashSet<>();

        for(String server : servers){
            addServer(server);
        }
    }

    public void addServer(String server) {
        servers.add(server);
        for(int i = 0; i < numReplicas; i++){
            long hash = hash(server + "-" + i);
            ring.put(hash,server);
        }
    }

    public void removeServer(String server){
        if(servers.remove(server)){
            for(int i = 0; i < numReplicas; i++){
                long hash = hash(server + "-" + i);
                ring.remove(hash);
            }
        }
    }

    public String getServer(String key) {
        if(ring.isEmpty()){
            return null;
        }
        long hash = hash(key);
        if(!ring.containsKey(hash)){
            // returns the least key greater than the given key
            // If there is no such key, returns the least key of the map
            java.util.Map.Entry<Long, String> entry = ring.higherEntry(hash);
            if(entry == null){
                hash = ring.firstKey();
            }else{
                hash = entry.getKey();
            }
        }
        return ring.get(hash);
    }

    private long hash(String key) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(key.getBytes());
            byte[] digest = md.digest();
            return ((long) (digest[0] & 0xFF) << 24) |
                    ((long) (digest[1] & 0xFF) << 16) |
                    ((long) (digest[2] & 0xFF) << 8) |
                    ((long) (digest[3] & 0xFF));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }

    public static void main(String[] args) {
        List<String> servers = Arrays.asList("S0", "S1", "S2", "S3", "S4", "S5");
        ConsistentHashing ch = new ConsistentHashing(3,servers);

        System.out.println("UserA is assigned to: " + ch.getServer("UserA"));
        System.out.println("UserB is assigned to: " + ch.getServer("UserB"));

        ch.addServer("S6");
        System.out.println("UserA is now assigned to: " + ch.getServer("UserA"));

        ch.removeServer("S2");
        System.out.println("UserB is now assigned to: " + ch.getServer("UserB"));



    }
}
