package com.sigmateam.sige;

import android.view.InputDevice;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class InputDeviceHelper {
    private static final String TAG = "InputDeviceHelper";

    public static int getInputSources() {
        int sources;
        int i = 0;
        for (int i2 : InputDevice.getDeviceIds()) {
            InputDevice device = InputDevice.getDevice(i2);
            if (device != null && (sources = device.getSources()) > 0) {
                i |= sources;
            }
        }
        return i;
    }

    public static void getMotionRanges(InputDevice inputDevice) {
        if (inputDevice != null) {
            List<InputDevice.MotionRange> motionRanges = inputDevice.getMotionRanges();
            for (int i = 0; i < motionRanges.size(); i++) {
                InputDevice.MotionRange motionRange = motionRanges.get(i);
                float fuzz = motionRange.getFuzz() + motionRange.getFlat();
                if (fuzz < 0.1f) {
                    fuzz = 0.1f;
                }
                onAxisInfo(motionRange.getAxis(), motionRange.getMin(), motionRange.getMax(), fuzz);
            }
        }
    }

    private static native void onAxisInfo(int i, float f, float f2, float f3);
}
