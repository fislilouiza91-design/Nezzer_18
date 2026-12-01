package com.taobao.message.opensdk.component.panel.helper;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.uicommon.model.Event;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ActionEventHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ACTION_0 = "default";
    public static final String ACTION_ALBUM = "album";
    public static final String ACTION_LOCAL_ALBUM = "local_photos";
    public static final String ACTION_LOCAL_CAMERA = "local_camera";
    public static final String ACTION_LOCAL_VIDEO = "local_videos";
    public static final String ACTION_PHOTO = "photo";
    public static final String ACTION_SCAN = "scancode";
    public static final String ACTION_SELECT_ADDRESS = "select_address";
    public static final String ACTION_SERVER = "server";
    public static final String ACTION_VIDEO = "video";
    private Map<String, ActionHandler> mExtendToolHandlerMap = new HashMap();
    private ActionHandler defaultHandler = new ActionHandler() { // from class: com.taobao.message.opensdk.component.panel.helper.ActionEventHelper.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.opensdk.component.panel.helper.ActionHandler
        public boolean execute(ActionEvent actionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-32972294")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-32972294", new Object[]{this, actionEvent})).booleanValue();
            }
            return false;
        }
    };

    public static class ActionEvent extends Event {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public ActionEvent(String str) {
            super(str);
        }

        public String action() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2020896841") ? (String) iSurgeon.surgeon$dispatch("-2020896841", new Object[]{this}) : this.name;
        }

        public void url(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-991337434")) {
                iSurgeon.surgeon$dispatch("-991337434", new Object[]{this, str});
            } else {
                this.arg0 = str;
            }
        }

        public String url() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1229521212") ? (String) iSurgeon.surgeon$dispatch("-1229521212", new Object[]{this}) : (String) this.arg0;
        }
    }

    public void dispatchAction(ActionEvent actionEvent) {
        ActionHandler actionHandler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "421448618")) {
            iSurgeon.surgeon$dispatch("421448618", new Object[]{this, actionEvent});
        } else if (!this.mExtendToolHandlerMap.containsKey(actionEvent.action()) || (actionHandler = this.mExtendToolHandlerMap.get(actionEvent.action())) == null) {
            this.defaultHandler.execute(actionEvent);
        } else {
            actionHandler.execute(actionEvent);
        }
    }

    public void registerActionHandler(String str, ActionHandler actionHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1809441043")) {
            iSurgeon.surgeon$dispatch("1809441043", new Object[]{this, str, actionHandler});
        } else {
            this.mExtendToolHandlerMap.put(str, actionHandler);
        }
    }

    public void setDefaultHandler(ActionHandler actionHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "93931415")) {
            iSurgeon.surgeon$dispatch("93931415", new Object[]{this, actionHandler});
        } else {
            if (actionHandler == null) {
                return;
            }
            this.defaultHandler = actionHandler;
        }
    }

    public void unregisterActionHandler(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1364543203")) {
            iSurgeon.surgeon$dispatch("-1364543203", new Object[]{this, str});
        } else {
            this.mExtendToolHandlerMap.remove(str);
        }
    }

    public void unregisterAllActionHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084610544")) {
            iSurgeon.surgeon$dispatch("2084610544", new Object[]{this});
        } else {
            this.mExtendToolHandlerMap.clear();
        }
    }
}
