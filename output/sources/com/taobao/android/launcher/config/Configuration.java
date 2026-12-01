package com.taobao.android.launcher.config;

import com.taobao.android.job.core.task.TaskFactory;
import com.taobao.android.job.core.task.TaskProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Configuration {
    public final TaskFactory<String, Void> factory;
    public final Generator<String> generator;
    public final String optimizedSwitch;
    public final TaskProvider<String, Void> provider;

    public static class Builder {
        private final TaskFactory<String, Void> factory;
        private final Generator<String> generator;
        private String optimizedSwitch = null;
        private final TaskProvider<String, Void> provider;

        public Builder(TaskFactory<String, Void> taskFactory, TaskProvider<String, Void> taskProvider, Generator<String> generator) {
            this.factory = taskFactory;
            this.provider = taskProvider;
            this.generator = generator;
        }

        public Builder bizSwitch(String str) {
            this.optimizedSwitch = str;
            return this;
        }

        public Configuration build() {
            return new Configuration(this.factory, this.provider, this.generator, this.optimizedSwitch);
        }
    }

    private Configuration(TaskFactory<String, Void> taskFactory, TaskProvider<String, Void> taskProvider, Generator<String> generator, String str) {
        this.provider = taskProvider;
        this.generator = generator;
        this.factory = taskFactory;
        this.optimizedSwitch = str;
    }
}
