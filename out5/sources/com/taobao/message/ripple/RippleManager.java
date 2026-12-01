package com.taobao.message.ripple;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseLazySingleInstance;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.ripple.datasource.ConfigDatasource;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.OfficialMessageDatasource;
import com.taobao.message.ripple.datasource.OfficialTabDatasource;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.impl.ConfigDatasourceImpl;
import com.taobao.message.ripple.datasource.impl.MessageDatasourceImpl;
import com.taobao.message.ripple.datasource.impl.OfficialMessageDatasourceImpl;
import com.taobao.message.ripple.datasource.impl.OfficialTabDatasourceImpl;
import com.taobao.message.ripple.datasource.impl.SessionDatasourceImpl;
import com.taobao.message.ripple.listener.RippleDatabaseChangeListener;
import com.taobao.message.ripple.listener.RippleModelConverter;
import com.taobao.message.ripple.protocol.RippleProtocolRegister;
import com.taobao.message.ripple.sync.task.MessageSyncTaskFactory;
import com.taobao.message.sync.MessageSyncFacade;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RippleManager extends BaseLazySingleInstance<RippleManager> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "ripple_sdk:RippleManager";
    private static RippleDatabaseChangeListener databaseChangeListener;
    private static RippleModelConverter modelConverter;

    public static class SingletonHolder {
        private static RippleManager instance = new RippleManager();

        private SingletonHolder() {
        }
    }

    public static RippleDatabaseChangeListener getRippleDatabaseChangedListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1517982577") ? (RippleDatabaseChangeListener) iSurgeon.surgeon$dispatch("-1517982577", new Object[0]) : databaseChangeListener;
    }

    public static RippleModelConverter getRippleDatabaseModelConverter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2002567014") ? (RippleModelConverter) iSurgeon.surgeon$dispatch("-2002567014", new Object[0]) : modelConverter;
    }

    public static synchronized void init(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836247451")) {
            iSurgeon.surgeon$dispatch("-836247451", new Object[]{str});
            return;
        }
        injectDatasource(str);
        RippleProtocolRegister.registerRippleBodyHandler();
        MessageSyncFacade.getInstance().registerTaskFactory(new MessageSyncTaskFactory(str));
    }

    private static void injectDatasource(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-271371393")) {
            iSurgeon.surgeon$dispatch("-271371393", new Object[]{str});
            return;
        }
        DataSourceManager.getInstance().register(MessageDatasource.class, str, new MessageDatasourceImpl(str));
        DataSourceManager.getInstance().register(OfficialMessageDatasource.class, str, new OfficialMessageDatasourceImpl(str));
        DataSourceManager.getInstance().register(SessionDatasource.class, str, new SessionDatasourceImpl(str));
        DataSourceManager.getInstance().register(ConfigDatasource.class, str, new ConfigDatasourceImpl(str, 0));
        DataSourceManager.getInstance().register(OfficialTabDatasource.class, str, new OfficialTabDatasourceImpl(str));
    }

    public static RippleManager instance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-187995218") ? (RippleManager) iSurgeon.surgeon$dispatch("-187995218", new Object[0]) : (RippleManager) SingletonHolder.instance.getLazy();
    }

    public static void setRippleDatabaseChangedListener(RippleDatabaseChangeListener rippleDatabaseChangeListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372332149")) {
            iSurgeon.surgeon$dispatch("-1372332149", new Object[]{rippleDatabaseChangeListener});
        } else {
            databaseChangeListener = rippleDatabaseChangeListener;
        }
    }

    public static void setRippleDatabaseModelConverter(RippleModelConverter rippleModelConverter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "348132936")) {
            iSurgeon.surgeon$dispatch("348132936", new Object[]{rippleModelConverter});
        } else {
            modelConverter = rippleModelConverter;
        }
    }

    /* JADX INFO: renamed from: costlyIdempotentOperation, reason: merged with bridge method [inline-methods] */
    public RippleManager m8costlyIdempotentOperation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224466429")) {
            return (RippleManager) iSurgeon.surgeon$dispatch("-1224466429", new Object[]{this});
        }
        Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.RippleManager.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void execute() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1664191497")) {
                    iSurgeon2.surgeon$dispatch("-1664191497", new Object[]{this});
                }
            }
        });
        return this;
    }
}
