package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f41603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f41604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f41605c;

    public class a extends i {
        @Override // com.bumptech.glide.load.engine.i
        public final boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean d(boolean z12, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class b extends i {
        @Override // com.bumptech.glide.load.engine.i
        public final boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean d(boolean z12, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    public class c extends i {
        @Override // com.bumptech.glide.load.engine.i
        public final boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean d(boolean z12, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    public class d extends i {
        @Override // com.bumptech.glide.load.engine.i
        public final boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean d(boolean z12, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class e extends i {
        @Override // com.bumptech.glide.load.engine.i
        public final boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean d(boolean z12, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z12 && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    static {
        new a();
        f41603a = new b();
        f41604b = new c();
        new d();
        f41605c = new e();
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z12, DataSource dataSource, EncodeStrategy encodeStrategy);
}
