package com.alibaba.appmonitor.model;

import hi.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MetricRepo {
    private static final int INIT_SIZE = 3;
    private static MetricRepo instance;
    public List<Metric> metrics;

    private MetricRepo(int i10) {
        this.metrics = new ArrayList(i10);
    }

    public static MetricRepo getRepo() {
        if (instance == null) {
            instance = new MetricRepo(3);
        }
        return instance;
    }

    public void add(Metric metric) {
        if (this.metrics.contains(metric)) {
            this.metrics.remove(metric);
        }
        this.metrics.add(metric);
    }

    public Metric getMetric(String str, String str2) {
        List<Metric> list;
        if (str == null || str2 == null || (list = this.metrics) == null) {
            return null;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Metric metric = this.metrics.get(i10);
            if (metric != null && metric.getModule().equals(str) && metric.getMonitorPoint().equals(str2)) {
                return metric;
            }
        }
        a.f13803j.getClass();
        Metric metricF = a.f(str, str2);
        if (metricF != null) {
            this.metrics.add(metricF);
        }
        return metricF;
    }

    public boolean remove(Metric metric) {
        if (this.metrics.contains(metric)) {
            return this.metrics.remove(metric);
        }
        return true;
    }

    public static MetricRepo getRepo(int i10) {
        return new MetricRepo(i10);
    }
}
