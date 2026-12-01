package com.taobao.monitor.impl.util;

import androidx.annotation.NonNull;
import com.lazada.msg.ui.component.translationpanel.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Printer {
    private final StringBuilder sb = new StringBuilder();

    public Printer append(Object obj) {
        this.sb.append(obj);
        return this;
    }

    public void clear() {
        StringBuilder sb = this.sb;
        sb.delete(0, sb.length());
    }

    public Printer createSection(String str) {
        StringBuilder sb = this.sb;
        sb.append("+ --------------------------------------------------------------------------------------------");
        sb.append("\n");
        i.b(this.sb, "| ", str, " :", "\n");
        return this;
    }

    public Printer createSubSection(String str) {
        i.b(this.sb, "| ", "  <", str, ">\n");
        return this;
    }

    public Printer enter() {
        this.sb.append("\n");
        return this;
    }

    public Printer tab() {
        this.sb.append("\t");
        return this;
    }

    @NonNull
    public String toString() {
        return this.sb.toString();
    }

    public Printer writeEnding() {
        this.sb.append("**********************************************************************************************");
        return this;
    }

    public Printer writeLine(String str) {
        i.b(this.sb, "| ", "  -> ", str, "\n");
        return this;
    }

    public Printer writeLineHeader() {
        StringBuilder sb = this.sb;
        sb.append("| ");
        sb.append("  -> ");
        return this;
    }

    public Printer writeTitle(String str) {
        i.b(this.sb, "****************************************** ", str, " *****************************************", "\n");
        return this;
    }

    public Printer writeLine(String str, String str2) {
        StringBuilder sb = this.sb;
        i.b(sb, "| ", "  -> ", str, "\t= ");
        sb.append(str2);
        sb.append("\n");
        return this;
    }
}
