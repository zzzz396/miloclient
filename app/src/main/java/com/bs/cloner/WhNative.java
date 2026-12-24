package com.bs.cloner;

public final class WhNative {
    static {
        System.loadLibrary("wh");
    }

    public static native String getTargetPackage();
    public static native String getTargetMainActivity();
    public static native String getTargetLibName();
    public static native String getDiscordUrl();
    public static native String getStatusUrl();
    public static native String getStatusApiUrl();
    public static native boolean verifyStatusPayload(String payload);
}
