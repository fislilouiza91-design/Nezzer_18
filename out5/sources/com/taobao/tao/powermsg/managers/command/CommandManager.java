package com.taobao.tao.powermsg.managers.command;

import android.util.SparseArray;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.powermsg.common.protocol.header.nano.HeaderV1;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.Command;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.powermsg.model.ICmdProcessor;
import cv1.a;
import uu1.e;
import uu1.l;
import yu1.g;
import yu1.h;
import yu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CommandManager {
    private static final String TAG = "CommandManager";
    private SparseArray<ICmdProcessor> mProcessor = new SparseArray<>();
    private g<Command> mNext = new g<Command>() { // from class: com.taobao.tao.powermsg.managers.command.CommandManager.3
        @Override // yu1.g
        public void accept(Command command) throws Exception {
            ICmdProcessor iCmdProcessor = (ICmdProcessor) CommandManager.this.mProcessor.get(command.header.subType);
            if (iCmdProcessor != null) {
                iCmdProcessor.OnCommand(command);
            }
            HeaderV1.Header header = command.header;
            MsgLog.i(CommandManager.TAG, "command:", header.topic, "subType:", Integer.valueOf(header.subType));
        }
    };

    public CommandManager() {
        internalRegister();
    }

    private void internalRegister() {
        register(MsgSubType.flowLimit, new LimitCmdProcessor());
        BlockCmdProcessor blockCmdProcessor = new BlockCmdProcessor();
        register(MsgSubType.addBlackList, blockCmdProcessor);
        register(MsgSubType.removeBlackList, blockCmdProcessor);
        register(MsgSubType.userToken, new SessionCmdProcessor());
        register(MsgSubType.connectState, new ConnectionCmdProcessor());
    }

    public void inject() {
        MsgLog.i(TAG, "inject");
        e<Package> observable = MsgRouter.getInstance().getControlStream().getObservable();
        i<Package> iVar = new i<Package>() { // from class: com.taobao.tao.powermsg.managers.command.CommandManager.2
            @Override // yu1.i
            public boolean test(Package r1) throws Exception {
                return r1.msg instanceof Command;
            }
        };
        observable.getClass();
        new io.reactivex.internal.operators.flowable.i(new io.reactivex.internal.operators.flowable.e(observable, iVar), new h<Package, Command>() { // from class: com.taobao.tao.powermsg.managers.command.CommandManager.1
            @Override // yu1.h
            public Command apply(Package r1) throws Exception {
                return (Command) r1.msg;
            }
        }).d(a.a).a(this.mNext);
    }

    public boolean internalExecute(int i, Package<BaseMessage> r8) {
        Ack ackExecuteCmd;
        Ack ackExecuteCmd2;
        ICmdProcessor iCmdProcessor = this.mProcessor.get(i);
        if (iCmdProcessor != null && r8 != null) {
            if (i == 301 && (ackExecuteCmd2 = ((BlockCmdProcessor) iCmdProcessor).executeCmd(r8)) != null) {
                r8.msg = ackExecuteCmd2;
                r8.sysCode = ackExecuteCmd2.sysCode;
                l.f(r8).subscribe(MsgRouter.getInstance().getControlStream());
                MsgLog.i(TAG, "addBlackList", ((BaseMessage) r8.msg).getID());
                return true;
            }
            if (i == 303 && (ackExecuteCmd = ((LimitCmdProcessor) iCmdProcessor).executeCmd(r8)) != null) {
                r8.msg = ackExecuteCmd;
                r8.sysCode = ackExecuteCmd.sysCode;
                l.f(r8).subscribe(MsgRouter.getInstance().getControlStream());
                MsgLog.i(TAG, "flowLimit", ((BaseMessage) r8.msg).getID());
                return true;
            }
        }
        return false;
    }

    public void register(int i, ICmdProcessor iCmdProcessor) {
        this.mProcessor.put(i, iCmdProcessor);
    }
}
