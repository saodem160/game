package com.cleveradssolutions.adapters;

import android.util.Log;
import com.cleveradssolutions.adapters.exchange.e;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static int a(String str) {
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "bottomleft":
                return 7;
            case "bottom":
                return 6;
            case "topleft":
                return 1;
            case "topright":
                return 3;
            case "bottomright":
                return 5;
            case "top":
                return 2;
            case "left":
                return 8;
            case "right":
                return 4;
            default:
                return 0;
        }
    }

    public static /* synthetic */ int b(int i) {
        switch (i) {
            case 1:
                return -1;
            case 2:
                return 0;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            default:
                throw null;
        }
    }

    public static /* synthetic */ String c(int i) {
        switch (i) {
            case 1:
                return "480x320";
            case 2:
                return "480x360";
            case 3:
                return "768x1024";
            case 4:
                return "1024x768";
            case 5:
                return "270x480";
            case 6:
                return "300x1050";
            case 7:
                return "320x480";
            case 8:
                return "360x480";
            case 9:
                return "360x540";
            case 10:
                return "480x640";
            case 11:
                return "576x1024";
            case 12:
                return "720x1280";
            case 13:
                return "768x1024";
            case 14:
                return "960x1280";
            case 15:
                return "1080x1920";
            case 16:
                return "1440x1920";
            case 17:
                return "300x200";
            case 18:
                return "320x240";
            case 19:
                return "400x225";
            case 20:
                return "400x300";
            case 21:
                return "480x270";
            case 22:
                return "480x320";
            case 23:
                return "640x360";
            case 24:
                return "640x480";
            case 25:
                return "1024x576";
            case 26:
                return "1280x720";
            case 27:
                return "1280x960";
            case 28:
                return "1920x800";
            case 29:
                return "1920x1080";
            case 30:
                return "1920x1440";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int d(int i) {
        if (i == 1) {
            return -1;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    if (i == 5) {
                        return 5;
                    }
                    throw null;
                }
            }
        }
        return i2;
    }

    public static ArrayList e(XmlPullParser xmlPullParser, int i, String str, String str2) throws XmlPullParserException, IOException {
        xmlPullParser.require(i, str, str2);
        return new ArrayList();
    }

    public static void f(Exception exc, StringBuilder sb, String str) {
        sb.append(Log.getStackTraceString(exc));
        e.b(str, sb.toString());
    }

    public static /* synthetic */ String g(int i) {
        switch (i) {
            case 1:
                return "LANDSCAPE_480x320";
            case 2:
                return "LANDSCAPE_480x360";
            case 3:
                return "LANDSCAPE_768x1024";
            case 4:
                return "LANDSCAPE_1024x768";
            case 5:
                return "VERTICAL_270x480";
            case 6:
                return "VERTICAL_300x1050";
            case 7:
                return "VERTICAL_320x480";
            case 8:
                return "VERTICAL_360x480";
            case 9:
                return "VERTICAL_360x540";
            case 10:
                return "VERTICAL_480x640";
            case 11:
                return "VERTICAL_576x1024";
            case 12:
                return "VERTICAL_720x1280";
            case 13:
                return "VERTICAL_768x1024";
            case 14:
                return "VERTICAL_960x1280";
            case 15:
                return "VERTICAL_1080x1920";
            case 16:
                return "VERTICAL_1440x1920";
            case 17:
                return "ASPECT_RATIO_300x200";
            case 18:
                return "ASPECT_RATIO_320x240";
            case 19:
                return "ASPECT_RATIO_400x225";
            case 20:
                return "ASPECT_RATIO_400x300";
            case 21:
                return "ASPECT_RATIO_480x270";
            case 22:
                return "ASPECT_RATIO_480x320";
            case 23:
                return "ASPECT_RATIO_640x360";
            case 24:
                return "ASPECT_RATIO_640x480";
            case 25:
                return "ASPECT_RATIO_1024x576";
            case 26:
                return "ASPECT_RATIO_1280x720";
            case 27:
                return "ASPECT_RATIO_1280x960";
            case 28:
                return "ASPECT_RATIO_1920x800";
            case 29:
                return "ASPECT_RATIO_1920x1080";
            case 30:
                return "ASPECT_RATIO_1920x1440";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String h(int i) {
        switch (i) {
            case 1:
                return "UNDEFINED";
            case 2:
                return "PLAYBACK_NOT_STARTED";
            case 3:
                return "PLAYING";
            case 4:
                return "PAUSED_BY_USER";
            case 5:
                return "PAUSED_AUTO";
            case 6:
                return "PLAYBACK_FINISHED";
            default:
                return "null";
        }
    }
}
