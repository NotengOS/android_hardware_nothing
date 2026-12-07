package com.nothing;

import com.nothing.ext.INtAacVibrator;
import com.nothing.ext.INtAdvancedThermalManager;
import com.nothing.ext.INtAnimationTracking;
import com.nothing.ext.INtAppOpsManager;
import com.nothing.ext.INtApplicationInfo;
import com.nothing.ext.INtBatteryStats;
import com.nothing.ext.INtChoreographerFrameInsert;
import com.nothing.ext.INtChoreographerTracking;
import com.nothing.ext.INtCrashHelper;
import com.nothing.ext.INtDualAppsManager;
import com.nothing.ext.INtExManager;
import com.nothing.ext.INtFeaturesUtils;
import com.nothing.ext.INtIconFactory;
import com.nothing.ext.INtInputLog;
import com.nothing.ext.INtInputMethodLog;
import com.nothing.ext.INtKafka;
import com.nothing.ext.INtLooperMonitor;
import com.nothing.ext.INtMotionEvent;
import com.nothing.ext.INtOnlineConfig;
import com.nothing.ext.INtOverScrollerManager;
import com.nothing.ext.INtPerfTrace;
import com.nothing.ext.INtPerformanceDataTracking;
import com.nothing.ext.INtPopUpViewHelper;
import com.nothing.ext.INtScrollerManager;
import com.nothing.ext.INtSettings;
import com.nothing.ext.INtTrackingUtils;
import com.nothing.ext.INtUsDexoptManager;
import com.nothing.ext.INtUtils;
import com.nothing.ext.INtViewImpl;
import com.nothing.ext.INtViewRootImpl;
import com.nothing.ext.INtWmDebugHelper;

public interface INtExtFactory {
    Object create(ExtType extType);

    Object getOrCreate(ExtType extType);

    public enum ExtType {
        NT_FEATURES_UTILS {
            @Override
            public Object get() {
                return INtFeaturesUtils.DEFAULT;
            }
        },
        NT_KAFKA {
            @Override
            public Object get() {
                return INtKafka.DEFAULT;
            }
        },
        NT_UTILS {
            @Override
            public Object get() {
                return INtUtils.DEFAULT;
            }
        },
        NT_ONLINE_CONFIG {
            @Override
            public Object get() {
                return INtOnlineConfig.DEFAULT;
            }
        },
        NT_LOOPER_MONITOR {
            @Override
            public Object get() {
                return INtLooperMonitor.DEFAULT;
            }
        },
        NT_VIEW_ROOT {
            @Override
            public Object get() {
                return INtViewRootImpl.DEFAULT;
            }
        },
        NT_POP_UP_VIEW_HELPER {
            @Override
            public Object get() {
                return INtPopUpViewHelper.DEFAULT;
            }
        },
        NT_MOTION_EVENT {
            @Override
            public Object get() {
                return INtMotionEvent.DEFAULT;
            }
        },
        NT_WM_DEBUG_HELPER {
            @Override
            public Object get() {
                return INtWmDebugHelper.DEFAULT;
            }
        },
        NT_ADVANCED_THERMAL_MANAGER {
            @Override
            public Object get() {
                return INtAdvancedThermalManager.DEFAULT;
            }
        },
        NT_EX_MANAGER {
            @Override
            public Object get() {
                return INtExManager.DEFAULT;
            }
        },
        NT_APPOPS_MANAGER {
            @Override
            public Object get() {
                return INtAppOpsManager.DEFAULT;
            }
        },
        NT_SETTINGS {
            @Override
            public Object get() {
                return INtSettings.DEFAULT;
            }
        },
        NT_DUAL_APPS_MANAGER {
            @Override
            public Object get() {
                return INtDualAppsManager.DEFAULT;
            }
        },
        NT_ICON {
            @Override
            public Object get() {
                return INtIconFactory.DEFAULT;
            }
        },
        NT_BATTERY_STATS {
            @Override
            public Object get() {
                return INtBatteryStats.DEFAULT;
            }
        },
        NT_TRACKING_UTILS {
            @Override
            public Object get() {
                return INtTrackingUtils.DEFAULT;
            }
        },
        NT_CRASH_HELPER {
            @Override
            public Object get() {
                return INtCrashHelper.DEFAULT;
            }
        },
        NT_ANIMATION_TRACKING {
            @Override
            public Object get() {
                return INtAnimationTracking.DEFAULT;
            }
        },
        NT_PERFORMANCE_DATA_TRACKING {
            @Override
            public Object get() {
                return INtPerformanceDataTracking.DEFAULT;
            }
        },
        NT_PERF_TRACE {
            @Override
            public Object get() {
                return INtPerfTrace.DEFAULT;
            }
        },
        NT_CHOREOGRAPHER_TRACKING {
            @Override
            public Object get() {
                return INtChoreographerTracking.DEFAULT;
            }
        },
        NT_INPUT_LOG {
            @Override
            public Object get() {
                return INtInputLog.DEFAULT;
            }
        },
        NT_US_DEXOPT_MANAGER {
            @Override
            public Object get() {
                return INtUsDexoptManager.DEFAULT;
            }
        },
        NT_OVERSCROLLER_MANAGER {
            @Override
            public Object get() {
                return INtOverScrollerManager.DEFAULT;
            }
        },
        NT_SCROLLER_MANAGER {
            @Override
            public Object get() {
                return INtScrollerManager.DEFAULT;
            }
        },
        NT_APPLICATION_INFO {
            @Override
            public Object get() {
                return INtApplicationInfo.DEFAULT;
            }
        },
        NT_INPUT_METHOD_LOG {
            @Override
            public Object get() {
                return INtInputMethodLog.DEFAULT;
            }
        },
        NT_AAC_VIBRATOR {
            @Override
            public Object get() {
                return INtAacVibrator.DEFAULT;
            }
        },
        NT_CHOREOGRAPHER_FRAMEINSERT {
            @Override
            public Object get() {
                return INtChoreographerFrameInsert.DEFAULT;
            }
        },
        NT_VIEW {
            @Override
            public Object get() {
                return INtViewImpl.DEFAULT;
            }
        };

        public Object get() {
            return null;
        }
    }
}
