package com.fyber.inneractive.sdk.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.protobuf.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class C2394z extends IOException {
    private static final long serialVersionUID = -6947486886997889499L;

    public C2394z(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
    }

    public C2394z(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }
}
