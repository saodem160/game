package com.json;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class f9 {
    public static final String a = "SSA_CORE.SDKController.runFunction";

    public static String a(g9 g9Var) {
        return String.format("%1$s('%2$s%3$s'%4$s)", a, g9Var.b(), a(g9Var.c()), b(g9Var));
    }

    private static String b(g9 g9Var) {
        return (g9Var.d() == null || g9Var.a() == null) ? "" : String.format(", '%1$s', '%2$s'", g9Var.d(), g9Var.a());
    }

    private static String a(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0) ? "" : jSONObject.toString();
    }
}
