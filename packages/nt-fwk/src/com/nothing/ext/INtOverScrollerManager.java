package com.nothing.ext;

import android.content.Context;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes4.dex */
public interface INtOverScrollerManager {
    public static final INtOverScrollerManager DEFAULT = new INtOverScrollerManager() { // from class: com.nothing.ext.INtOverScrollerManager.1
    };

    default void setFriction(float friction) {
    }

    default boolean isFinished() {
        return false;
    }

    default int getCurrX() {
        return -1;
    }

    default int getCurrY() {
        return -1;
    }

    default int getFinalX() {
        return -1;
    }

    default int getFinalY() {
        return -1;
    }

    default boolean getOptHelperEnable() {
        return false;
    }

    default void forceFinished(boolean finished) {
    }

    default float getCurrVelocity() {
        return -1.0f;
    }

    default int getStartX() {
        return -1;
    }

    default int getStartY() {
        return -1;
    }

    default int getDuration() {
        return -1;
    }

    default void extendDuration(int extend) {
    }

    default int timePassed() {
        return -1;
    }

    default void setFinalX(int x) {
    }

    default void setFinalY(int y) {
    }

    default boolean computeScrollOffset() {
        return false;
    }

    default void startScroll(int startX, int startY, int dx, int dy) {
    }

    default void startScroll(int startX, int startY, int dx, int dy, int duration) {
    }

    default boolean springBack(int startX, int startY, int minX, int maxX, int minY, int maxY) {
        return false;
    }

    default void flingX(int startX, int velocityX, int minX, int maxX) {
    }

    default void flingX(int startX, int velocityX, int minX, int maxX, int overX) {
    }

    default void flingY(int startY, int velocityY, int minY, int maxY) {
    }

    default void flingY(int startY, int velocityY, int minY, int maxY, int overY) {
    }

    default void notifyHorizontalEdgeReached(int startX, int finalX, int overX) {
    }

    default void notifyVerticalEdgeReached(int startY, int finalY, int overY) {
    }

    default boolean isOverScrolled() {
        return false;
    }

    default void abortAnimation() {
    }

    default boolean isScrollingInDirection(float xvel, float yvel) {
        return false;
    }

    default boolean hookOverScroller(Context context, Interpolator interpolator) {
        return false;
    }

    default Interpolator getInterpolator(Interpolator interpolator) {
        return interpolator;
    }

    default void setInterpolator(Interpolator interpolator) {
    }

    default boolean getForceUsingNtUI() {
        return false;
    }
}
