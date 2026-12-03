package com.bytedance.adsdk.ugeno.JXs;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
interface Lxb {
    int LD(int i, int i2, int i3);

    View LD(int i);

    int Lxb(int i, int i2, int i3);

    int Lxb(View view);

    int Lxb(View view, int i, int i2);

    View Lxb(int i);

    void Lxb(View view, int i, int i2, lk lkVar);

    void Lxb(lk lkVar);

    boolean Lxb();

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<lk> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void setFlexLines(List<lk> list);
}
