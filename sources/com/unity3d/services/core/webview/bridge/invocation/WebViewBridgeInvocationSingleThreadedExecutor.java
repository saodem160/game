package com.unity3d.services.core.webview.bridge.invocation;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public class WebViewBridgeInvocationSingleThreadedExecutor {
    private static WebViewBridgeInvocationSingleThreadedExecutor instance;
    private ExecutorService _ExecutorService = Executors.newSingleThreadExecutor();

    private WebViewBridgeInvocationSingleThreadedExecutor() {
    }

    public static WebViewBridgeInvocationSingleThreadedExecutor getInstance() {
        WebViewBridgeInvocationSingleThreadedExecutor webViewBridgeInvocationSingleThreadedExecutor = instance;
        if (webViewBridgeInvocationSingleThreadedExecutor != null) {
            return webViewBridgeInvocationSingleThreadedExecutor;
        }
        WebViewBridgeInvocationSingleThreadedExecutor webViewBridgeInvocationSingleThreadedExecutor2 = new WebViewBridgeInvocationSingleThreadedExecutor();
        instance = webViewBridgeInvocationSingleThreadedExecutor2;
        return webViewBridgeInvocationSingleThreadedExecutor2;
    }

    public ExecutorService getExecutorService() {
        return this._ExecutorService;
    }
}
