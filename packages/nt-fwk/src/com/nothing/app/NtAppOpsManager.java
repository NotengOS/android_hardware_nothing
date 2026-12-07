package com.nothing.app;

import android.app.AppOpsManager;
import com.nothing.INtExtFactory;
import com.nothing.NtExtFactory;
import com.nothing.ext.INtAppOpsManager;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class NtAppOpsManager {
    public static final int CUSTOM_NUM_OP = 1005;
    public static final int OP_CUSTOM_NONE = 1000;
    private static INtAppOpsManager sImpl = (INtAppOpsManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_APPOPS_MANAGER);

    public static int getOpDualApp() {
        return sImpl.getOpDualApp();
    }

    public static int getOpAppLocker() {
        return sImpl.getOpAppLocker();
    }

    public static int getOpNtGame() {
        return sImpl.getOpNtGame();
    }

    public static int getOpHiddenApp() {
        return sImpl.getOpHiddenApp();
    }

    public static int getOpNone() {
        return sImpl.getOpNone();
    }

    public static int getNumOp() {
        return sImpl.getNumOp();
    }

    public static void putStrToOp(HashMap<String, Integer> out) {
        sImpl.putStrToOp(out);
    }

    public static void validate() {
        sImpl.validate();
    }

    public static int opToSwitch(int op) {
        return sImpl.opToSwitch(op);
    }

    public static String opToName(int op) {
        return sImpl.opToName(op);
    }

    public static String opToPublicName(int op) {
        return sImpl.opToPublicName(op);
    }

    public static int strDebugOpToOp(String op) {
        return sImpl.strDebugOpToOp(op);
    }

    public static String opToPermission(int op) {
        return sImpl.opToPermission(op);
    }

    public static String opToRestriction(int op) {
        return sImpl.opToRestriction(op);
    }

    public static int opToPccMode(int op) {
        return sImpl.opToPccMode(op);
    }

    public static AppOpsManager.RestrictionBypass opAllowSystemBypassRestriction(int op) {
        return sImpl.opAllowSystemBypassRestriction(op);
    }

    public static int opToDefaultMode(int op) {
        return sImpl.opToDefaultMode(op);
    }

    public static boolean opRestrictsRead(int op) {
        return sImpl.opRestrictsRead(op);
    }

    public static boolean opAllowsReset(int op) {
        return sImpl.opAllowsReset(op);
    }

    public static String[] getOpStrs() {
        return sImpl.getOpStrs();
    }

    public static int getNumOps() {
        return sImpl.getNumOps();
    }

    public static int checkArgumentInRange(int value, int lower, int upper, String valueName) {
        return sImpl.checkArgumentInRange(value, lower, upper, valueName);
    }

    public static int[] checkArrayElementsInRange(int[] value, int lower1, int upper1, int lower2, int upper2, String valueName) {
        return sImpl.checkArrayElementsInRange(value, lower1, upper1, lower2, upper2, valueName);
    }

    private NtAppOpsManager() {
    }
}
