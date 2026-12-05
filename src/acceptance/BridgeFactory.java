
package acceptance;

public class BridgeFactory {

    public static ProjectSystemBridge createBridge() {

        String type = System.getProperty("bridge", "stub");

        if ("stub".equals(type)) {
            return new ProjectSystemStub();
        }

        throw new IllegalArgumentException(
                "Unknown bridge type: " + type);
    }
}
