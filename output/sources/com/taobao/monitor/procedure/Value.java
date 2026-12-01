package com.taobao.monitor.procedure;

import android.os.SystemClock;
import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.monitor.procedure.model.Biz;
import com.taobao.monitor.procedure.model.Event;
import com.taobao.monitor.procedure.model.Stage;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Value {
    private static final String TAG = "Value";
    private Map<String, Biz> bizIndex;
    private List<Biz> bizs;
    private Map<String, Integer> counters;
    private List<Event> events;
    private final boolean independent;
    private final boolean parentNeedStats;
    private Map<String, Object> properties;
    private String session;
    private final String simpleTopic;
    private List<Stage> stages;
    private Map<String, Object> statistics;
    private List<Map<String, Object>> subTasks;
    private List<Value> subValues;
    private long timestamp = SystemClock.uptimeMillis();
    private final String topic;

    public Value(String str, boolean z12, boolean z13) {
        int i12;
        this.topic = str;
        int iLastIndexOf = str.lastIndexOf(MMYYInputEditText.Separator);
        if (iLastIndexOf == -1 || str.length() <= (i12 = iLastIndexOf + 1)) {
            this.simpleTopic = str;
        } else {
            this.simpleTopic = str.substring(i12);
        }
        this.independent = z12;
        this.parentNeedStats = z13;
        initialize();
    }

    private void initialize() {
        this.subValues = new LinkedList();
        this.subTasks = new LinkedList();
        this.events = new LinkedList();
        this.stages = new LinkedList();
        this.statistics = new ConcurrentHashMap();
        this.counters = new ConcurrentHashMap();
        this.properties = new ConcurrentHashMap();
        this.bizs = new LinkedList();
        this.bizIndex = new ConcurrentHashMap();
    }

    public Value addBiz(String str, Map<String, Object> map) {
        if (str != null) {
            Biz biz = this.bizIndex.get(str);
            if (biz == null) {
                biz = new Biz(str, map);
                this.bizIndex.put(str, biz);
                synchronized (this.bizs) {
                    this.bizs.add(biz);
                }
            }
            biz.addProperties(map);
        }
        return this;
    }

    public Value addBizAbTest(String str, Map<String, Object> map) {
        if (str != null) {
            Biz biz = this.bizIndex.get(str);
            if (biz == null) {
                biz = new Biz(str, null);
                this.bizIndex.put(str, biz);
                synchronized (this.bizs) {
                    this.bizs.add(biz);
                }
            }
            biz.addAbTest(map);
        }
        return this;
    }

    public Value addBizStage(String str, Map<String, Object> map) {
        if (str != null) {
            Biz biz = this.bizIndex.get(str);
            if (biz == null) {
                biz = new Biz(str, null);
                this.bizIndex.put(str, biz);
                synchronized (this.bizs) {
                    this.bizs.add(biz);
                }
            }
            biz.addStage(map);
        }
        return this;
    }

    public Value addProperty(String str, Object obj) {
        if (obj != null && str != null) {
            this.properties.put(str, obj);
        }
        return this;
    }

    public Value addSession(String str) {
        this.session = str;
        return this;
    }

    public Value addStatistic(String str, Object obj) {
        if (obj != null && str != null) {
            this.statistics.put(str, obj);
        }
        return this;
    }

    public Value addSubTask(Map<String, Object> map) {
        if (map != null && this.subTasks.size() <= 200) {
            this.subTasks.add(map);
        }
        return this;
    }

    public Value addSubValue(Value value) {
        if (value != null) {
            String str = value.simpleTopic;
            if (!TextUtils.isEmpty(str)) {
                Integer num = this.counters.get(str);
                if (num == null) {
                    this.counters.put(str, 1);
                } else {
                    this.counters.put(str, Integer.valueOf(num.intValue() + 1));
                }
                if (value.parentNeedStats) {
                    Iterator<Stage> it = value.stages.iterator();
                    while (it.hasNext()) {
                        char[] charArray = it.next().name().toCharArray();
                        char c12 = charArray[0];
                        if (c12 >= 'a') {
                            charArray[0] = (char) (c12 - ' ');
                        }
                        String strB = d.b(str, String.valueOf(charArray));
                        Integer num2 = this.counters.get(strB);
                        if (num2 == null) {
                            this.counters.put(strB, 1);
                        } else {
                            this.counters.put(strB, Integer.valueOf(num2.intValue() + 1));
                        }
                    }
                }
                synchronized (this.subValues) {
                    try {
                        if (!value.independent) {
                            this.subValues.add(value);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return this;
            }
        }
        return this;
    }

    public List<Biz> bizs() {
        return this.bizs;
    }

    public Map<String, Integer> counters() {
        return this.counters;
    }

    public Value event(Event event) {
        if (event == null) {
            return this;
        }
        synchronized (this.events) {
            this.events.add(event);
        }
        return this;
    }

    public List<Event> events() {
        return this.events;
    }

    public Map<String, Object> properties() {
        return this.properties;
    }

    public Value removeSubValue(Value value) {
        if (value == null) {
            return this;
        }
        synchronized (this.subValues) {
            this.subValues.remove(value);
        }
        return this;
    }

    public String session() {
        return this.session;
    }

    public String simpleTopic() {
        return this.simpleTopic;
    }

    public Value stage(Stage stage) {
        if (stage == null) {
            return this;
        }
        synchronized (this.stages) {
            this.stages.add(stage);
        }
        return this;
    }

    public List<Stage> stages() {
        return this.stages;
    }

    public Map<String, Object> statistics() {
        return this.statistics;
    }

    public List<Map<String, Object>> subTasks() {
        return this.subTasks;
    }

    public List<Value> subValues() {
        return this.subValues;
    }

    public Value summary() {
        Value value = new Value(this.simpleTopic, this.independent, this.parentNeedStats);
        value.stages = this.stages;
        value.properties = this.properties;
        return value;
    }

    public long timestamp() {
        return this.timestamp;
    }

    public String toString() {
        return this.topic;
    }

    public String topic() {
        return this.topic;
    }
}
