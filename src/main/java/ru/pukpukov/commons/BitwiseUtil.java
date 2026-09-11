package ru.pukpukov.commons;

public class BitwiseUtil {
    
    public static long mask(int nbits) {
        assert nbits >= 0 && nbits <= 64 : "<0 or >64 mask is invalid; got "+nbits;
        if (nbits == 64) return -1;
        return maskStrict(nbits);
    }
    
    public static long maskStrict(int nbits) {
        assert nbits > 0 && nbits < 64 : "0 bits or 64 bits mask is pointless; <0 or >64 is invalid; got "+nbits;
        return (1L << nbits) - 1;
    }
    
}
