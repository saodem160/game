package com.sigmateam.sige.ad;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class AdInfo {
    private String m_id;
    private String m_internalId;
    private boolean m_shown;
    private boolean m_available = false;
    private boolean m_autoCache = false;

    public AdInfo(String str, String str2) {
        this.m_id = str;
        this.m_internalId = str2;
    }

    public boolean autoCache() {
        return this.m_autoCache;
    }

    public synchronized boolean available() {
        return this.m_available;
    }

    public String id() {
        return this.m_id;
    }

    public String internalId() {
        return this.m_internalId;
    }

    public synchronized boolean isShown() {
        return this.m_shown;
    }

    public boolean isValid() {
        return !this.m_id.equalsIgnoreCase("");
    }

    public void setAutoCache(boolean z) {
        this.m_autoCache = z;
    }

    public synchronized void setAvailable(boolean z) {
        this.m_available = z;
    }

    public synchronized void setShown(boolean z) {
        try {
            if (this.m_shown != z) {
                this.m_shown = z;
                if (z) {
                    shown();
                } else {
                    hidden();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void cache() {
    }

    public void hidden() {
    }

    public void hide() {
    }

    public void rewarded() {
    }

    public void show() {
    }

    public void shown() {
    }
}
