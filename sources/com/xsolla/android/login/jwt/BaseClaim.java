package com.xsolla.android.login.jwt;

import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
class BaseClaim implements Claim {
    @Override // com.xsolla.android.login.jwt.Claim
    public <T> T[] asArray(Class<T> cls) throws DecodeException {
        return (T[]) ((Object[]) Array.newInstance((Class<?>) cls, 0));
    }

    @Override // com.xsolla.android.login.jwt.Claim
    public Boolean asBoolean() {
        return null;
    }

    @Override // com.xsolla.android.login.jwt.Claim
    public Date asDate() {
        return null;
    }

    @Override // com.xsolla.android.login.jwt.Claim
    public Double asDouble() {
        return null;
    }

    @Override // com.xsolla.android.login.jwt.Claim
    public Integer asInt() {
        return null;
    }

    @Override // com.xsolla.android.login.jwt.Claim
    public <T> List<T> asList(Class<T> cls) throws DecodeException {
        return Collections.EMPTY_LIST;
    }

    @Override // com.xsolla.android.login.jwt.Claim
    public Long asLong() {
        return null;
    }

    @Override // com.xsolla.android.login.jwt.Claim
    public <T> T asObject(Class<T> cls) throws DecodeException {
        return null;
    }

    @Override // com.xsolla.android.login.jwt.Claim
    public String asString() {
        return null;
    }
}
