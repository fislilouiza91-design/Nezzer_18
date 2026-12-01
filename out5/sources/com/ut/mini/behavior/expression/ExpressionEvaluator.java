package com.ut.mini.behavior.expression;

import com.ut.mini.UTEvent;
import com.ut.mini.behavior.data.Data;
import com.ut.mini.behavior.data.DataKey;
import com.ut.mini.behavior.data.LogicalType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionEvaluator {
    private Map<String, BinaryOperator> mOperatorMap;

    public static class SingletonHolder {
        private static ExpressionEvaluator instance = new ExpressionEvaluator();

        private SingletonHolder() {
        }
    }

    private Map<String, BinaryOperator> buildOperator() {
        HashMap map = new HashMap();
        EqualsOperator equalsOperator = new EqualsOperator();
        map.put(equalsOperator.getOperatorSymbol(), equalsOperator);
        NotEqualsOperator notEqualsOperator = new NotEqualsOperator();
        map.put(notEqualsOperator.getOperatorSymbol(), notEqualsOperator);
        GreaterThanOperator greaterThanOperator = new GreaterThanOperator();
        map.put(greaterThanOperator.getOperatorSymbol(), greaterThanOperator);
        GreaterThanOrEqualsOperator greaterThanOrEqualsOperator = new GreaterThanOrEqualsOperator();
        map.put(greaterThanOrEqualsOperator.getOperatorSymbol(), greaterThanOrEqualsOperator);
        LessThanOperator lessThanOperator = new LessThanOperator();
        map.put(lessThanOperator.getOperatorSymbol(), lessThanOperator);
        LessThanOrEqualsOperator lessThanOrEqualsOperator = new LessThanOrEqualsOperator();
        map.put(lessThanOrEqualsOperator.getOperatorSymbol(), lessThanOrEqualsOperator);
        NumberEqualsOperator numberEqualsOperator = new NumberEqualsOperator();
        map.put(numberEqualsOperator.getOperatorSymbol(), numberEqualsOperator);
        InOperator inOperator = new InOperator();
        map.put(inOperator.getOperatorSymbol(), inOperator);
        NinOperator ninOperator = new NinOperator();
        map.put(ninOperator.getOperatorSymbol(), ninOperator);
        EkOperator ekOperator = new EkOperator();
        map.put(ekOperator.getOperatorSymbol(), ekOperator);
        NekOperator nekOperator = new NekOperator();
        map.put(nekOperator.getOperatorSymbol(), nekOperator);
        return map;
    }

    private boolean evaluateDataSimple(Data data, Map<String, String> map) {
        BinaryOperator binaryOperator;
        if (data == null || map == null || (binaryOperator = this.mOperatorMap.get(data.operator)) == null) {
            return false;
        }
        return binaryOperator.apply(map.get(DataKey.getInstance().getDataKey(data.key)), data.value);
    }

    public static ExpressionEvaluator getInstance() {
        return SingletonHolder.instance;
    }

    public boolean evaluateData(Data data, Map<String, String> map) {
        if (data == null || map == null) {
            return false;
        }
        List<Data> list = data.dataList;
        if (list == null) {
            return evaluateDataSimple(data, map);
        }
        String value = data.operator;
        if (value == null) {
            value = LogicalType.AND.getValue();
        }
        if (value.equalsIgnoreCase(LogicalType.AND.getValue())) {
            Iterator<Data> it = list.iterator();
            while (it.hasNext()) {
                if (!evaluateData(it.next(), map)) {
                    return false;
                }
            }
            return true;
        }
        if (value.equalsIgnoreCase(LogicalType.OR.getValue())) {
            Iterator<Data> it2 = list.iterator();
            while (it2.hasNext()) {
                if (evaluateData(it2.next(), map)) {
                    return true;
                }
            }
        }
        return false;
    }

    private ExpressionEvaluator() {
        this.mOperatorMap = buildOperator();
    }

    private boolean evaluateDataSimple(Data data, UTEvent uTEvent) {
        BinaryOperator binaryOperator;
        if (data == null || uTEvent == null || (binaryOperator = this.mOperatorMap.get(data.operator)) == null) {
            return false;
        }
        return binaryOperator.apply(uTEvent.get(DataKey.getInstance().getDataKey(data.key)), data.value);
    }

    public boolean evaluateData(Data data, UTEvent uTEvent) {
        if (data == null || uTEvent == null) {
            return false;
        }
        List<Data> list = data.dataList;
        if (list != null) {
            String value = data.operator;
            if (value == null) {
                value = LogicalType.AND.getValue();
            }
            if (value.equalsIgnoreCase(LogicalType.AND.getValue())) {
                Iterator<Data> it = list.iterator();
                while (it.hasNext()) {
                    if (!evaluateData(it.next(), uTEvent)) {
                        return false;
                    }
                }
                return true;
            }
            if (value.equalsIgnoreCase(LogicalType.OR.getValue())) {
                Iterator<Data> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (evaluateData(it2.next(), uTEvent)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return evaluateDataSimple(data, uTEvent);
    }
}
