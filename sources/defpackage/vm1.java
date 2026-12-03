package defpackage;

import com.json.mediationsdk.testSuite.TestSuiteActivity;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vm1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ TestSuiteActivity b;

    public /* synthetic */ vm1(TestSuiteActivity testSuiteActivity, int i) {
        this.a = i;
        this.b = testSuiteActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        TestSuiteActivity testSuiteActivity = this.b;
        switch (i) {
            case 0:
                TestSuiteActivity.a(testSuiteActivity);
                break;
            default:
                TestSuiteActivity.b(testSuiteActivity);
                break;
        }
    }
}
