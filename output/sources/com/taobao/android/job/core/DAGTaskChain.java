package com.taobao.android.job.core;

import com.taobao.android.job.core.graph.DependencyAware;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DAGTaskChain<T> {
    private final DependencyAware<T> source;

    public static class Begin<T> {
        private final DependencyAware<T> source;
        private final T task;

        public Begin(DependencyAware<T> dependencyAware, T t7) {
            this.source = dependencyAware;
            this.task = t7;
        }

        public static <T> Begin<T> begin(DependencyAware<T> dependencyAware, T t7) {
            return new Begin<>(dependencyAware, t7);
        }

        @SafeVarargs
        public final void then(T t7, T... tArr) {
            Then.from(this.source, this.task).then(t7, tArr);
        }
    }

    public static class Ending<T> {
        private final DependencyAware<T> source;

        public Ending(DependencyAware<T> dependencyAware, T t7) {
            dependencyAware.addAsDependentOnAllLeafNodes(t7);
            this.source = dependencyAware;
        }

        public static <T> Ending<T> endWith(DependencyAware<T> dependencyAware, T t7) {
            return new Ending<>(dependencyAware, t7);
        }

        public Starting<T> startWith(T t7) {
            return new Starting<>(this.source, t7);
        }
    }

    public static class Starting<T> {
        private final DependencyAware<T> source;

        public Starting(DependencyAware<T> dependencyAware, T t7) {
            this.source = dependencyAware;
            dependencyAware.addAsDependencyToAllInitialNodes(t7);
        }

        public static <T> Starting<T> startWith(DependencyAware<T> dependencyAware, T t7) {
            return new Starting<>(dependencyAware, t7);
        }

        public Ending<T> endWith(T t7) {
            return new Ending<>(this.source, t7);
        }
    }

    public static class Then<T> {
        private final DependencyAware<T> source;
        private final T task;

        public Then(DependencyAware<T> dependencyAware, T t7) {
            this.source = dependencyAware;
            this.task = t7;
        }

        public static <T> Then<T> from(DependencyAware<T> dependencyAware, T t7) {
            return new Then<>(dependencyAware, t7);
        }

        @SafeVarargs
        public final void then(T t7, T... tArr) {
            this.source.addDependency(this.task, t7);
            for (T t12 : tArr) {
                this.source.addDependency(this.task, t12);
            }
        }
    }

    private DAGTaskChain(DependencyAware<T> dependencyAware) {
        this.source = dependencyAware;
    }

    public static <T, R> DAGTaskChain<T> from(DAGStage<T, R> dAGStage) {
        return new DAGTaskChain<>(dAGStage.asGraph());
    }

    public Begin<T> beginWith(T t7) {
        return Begin.begin(this.source, t7);
    }

    public Then<T> createInitialTask(T t7) {
        this.source.addIndependent(t7);
        return new Then<>(this.source, t7);
    }

    public void createTaskPair(T t7, T t12) {
        this.source.addDependency(t7, t12);
    }

    public Ending<T> endWith(T t7) {
        return Ending.endWith(this.source, t7);
    }

    public Starting<T> startWith(T t7) {
        return Starting.startWith(this.source, t7);
    }
}
