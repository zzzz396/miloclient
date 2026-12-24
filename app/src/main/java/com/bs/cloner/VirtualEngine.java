package com.bs.cloner;

public final class VirtualEngine {
    static {
        System.loadLibrary("bsdebug");
    }

    public static native void nativeDisableAutofill(Object view);
}
