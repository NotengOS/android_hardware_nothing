package com.nothing.ext;

import android.app.AppOpsManager;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public interface INtAppOpsManager {
    public static final INtAppOpsManager DEFAULT = new INtAppOpsManager() { // from class: com.nothing.ext.INtAppOpsManager.1
    };

    default int getOpDualApp() {
        return -1;
    }

    default int getOpAppLocker() {
        return -1;
    }

    default int getOpNtGame() {
        return -1;
    }

    default int getOpHiddenApp() {
        return -1;
    }

    default int getOpNone() {
        return 180;
    }

    default int getNumOp() {
        return 179;
    }

    default void validate() {
    }

    default void putStrToOp(HashMap<String, Integer> out) {
    }

    default int opToSwitch(int op) {
        return -1;
    }

    default String opToName(int op) {
        return "Unknown(" + op + NavigationBarInflaterView.KEY_CODE_END;
    }

    default String opToPublicName(int op) {
        return "";
    }

    default int strDebugOpToOp(String op) {
        return -1;
    }

    default String opToPermission(int op) {
        return "";
    }

    default String opToRestriction(int op) {
        return "";
    }

    default int opToPccMode(int op) {
        return -1;
    }

    default AppOpsManager.RestrictionBypass opAllowSystemBypassRestriction(int op) {
        return null;
    }

    default int opToDefaultMode(int op) {
        return -1;
    }

    default boolean opRestrictsRead(int op) {
        return false;
    }

    default boolean opAllowsReset(int op) {
        return true;
    }

    default String[] getOpStrs() {
        return new String[0];
    }

    default int getNumOps() {
        return 0;
    }

    default int checkArgumentInRange(int value, int lower, int upper, String valueName) {
        return value;
    }

    default int[] checkArrayElementsInRange(int[] value, int lower1, int upper1, int lower2, int upper2, String valueName) {
        return value;
    }

    default int fixIdx(int op) {
        return op;
    }
}
