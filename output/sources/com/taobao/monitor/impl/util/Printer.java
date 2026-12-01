package com.taobao.monitor.impl.util;

import androidx.annotation.NonNull;
import com.lazada.msg.ui.component.translationpanel.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Printer {

    /* JADX INFO: renamed from: sb, reason: collision with root package name */
    private final StringBuilder f48977sb = new StringBuilder();

    public Printer append(Object obj) {
        this.f48977sb.append(obj);
        return this;
    }

    public void clear() {
        StringBuilder sb2 = this.f48977sb;
        sb2.delete(0, sb2.length());
    }

    public Printer createSection(String str) {
        StringBuilder sb2 = this.f48977sb;
        sb2.append("+ --------------------------------------------------------------------------------------------");
        sb2.append("\n");
        i.b(this.f48977sb, "| ", str, " :", "\n");
        return this;
    }

    public Printer createSubSection(String str) {
        i.b(this.f48977sb, "| ", "  <", str, ">\n");
        return this;
    }

    public Printer enter() {
        this.f48977sb.append("\n");
        return this;
    }

    public Printer tab() {
        this.f48977sb.append("\t");
        return this;
    }

    @NonNull
    public String toString() {
        return this.f48977sb.toString();
    }

    public Printer writeEnding() {
        this.f48977sb.append("**********************************************************************************************");
        return this;
    }

    public Printer writeLine(String str) {
        i.b(this.f48977sb, "| ", "  -> ", str, "\n");
        return this;
    }

    public Printer writeLineHeader() {
        StringBuilder sb2 = this.f48977sb;
        sb2.append("| ");
        sb2.append("  -> ");
        return this;
    }

    public Printer writeTitle(String str) {
        i.b(this.f48977sb, "****************************************** ", str, " *****************************************", "\n");
        return this;
    }

    public Printer writeLine(String str, String str2) {
        StringBuilder sb2 = this.f48977sb;
        i.b(sb2, "| ", "  -> ", str, "\t= ");
        sb2.append(str2);
        sb2.append("\n");
        return this;
    }
}
