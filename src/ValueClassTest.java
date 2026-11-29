import java.lang.ref.Reference;

record PixelI(byte r, byte g, byte b) {}
value record PixelV(byte r, byte g, byte b) {}   // 24 bits + null : peut être aplati

record PointI(int x, int y) {}
value record PointV(int x, int y) {}             // 64 bits + null : trop gros pour être aplati

static final int N = 10_000_000;

static long usedBytes() {
    for (int i = 0; i < 3; i++) {
        System.gc();
    }
    var rt = Runtime.getRuntime();
    return rt.totalMemory() - rt.freeMemory();
}

static Object fill(String kind) {
    return switch (kind) {
        case "pixel-identity" -> {
            var a = new PixelI[N];
            for (int i = 0; i < N; i++) {
              a[i] = new PixelI((byte) i, (byte) (i >> 8), (byte) (i >> 16));
            }
            yield a;
        }
        case "pixel-value" -> {
            var a = new PixelV[N];
            for (int i = 0; i < N; i++) {
               a[i] = new PixelV((byte) i, (byte) (i >> 8), (byte) (i >> 16));
            }
            yield a;
        }
        case "point-identity" -> {
            var a = new PointI[N];
            for (int i = 0; i < N; i++) {
              a[i] = new PointI(i, -i);
            }
            yield a;
        }
        case "point-value" -> {
            var a = new PointV[N];
            for (int i = 0; i < N; i++) {
              a[i] = new PointV(i, -i);
            }
            yield a;
        }
        default -> throw new IllegalArgumentException("variante inconnue : " + kind + " (pixel-identity, pixel-value, point-identity, point-value)");
    };
}

void main(String[] args) {
    if (args.length != 1) {
        IO.println("usage : java --enable-preview Demo.java <pixel-identity|pixel-value|point-identity|point-value>");
        return;
    }
    var kind = args[0];

    long before = usedBytes();
    Object array = fill(kind);
    long after = usedBytes();

    long bytes = after - before;
    IO.println(kind + " : " + bytes / (1024 * 1024) + " Mo, soit " + bytes / N + " octets par élément");

    Reference.reachabilityFence(array);   // garde le tableau vivant jusqu'à la mesure
}
