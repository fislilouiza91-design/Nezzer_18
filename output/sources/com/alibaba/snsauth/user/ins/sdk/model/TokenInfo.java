package com.alibaba.snsauth.user.ins.sdk.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TokenInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String access_token;
    private User user;

    public static class User {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String full_name;
        private String id;
        private String profile_picture;
        private String username;

        public String getFull_name() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-995896744") ? (String) iSurgeon.surgeon$dispatch("-995896744", new Object[]{this}) : this.full_name;
        }

        public String getId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1707160020") ? (String) iSurgeon.surgeon$dispatch("1707160020", new Object[]{this}) : this.id;
        }

        public String getProfile_picture() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-729655675") ? (String) iSurgeon.surgeon$dispatch("-729655675", new Object[]{this}) : this.profile_picture;
        }

        public String getUsername() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "776828815") ? (String) iSurgeon.surgeon$dispatch("776828815", new Object[]{this}) : this.username;
        }

        public void setFull_name(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1521734430")) {
                iSurgeon.surgeon$dispatch("1521734430", new Object[]{this, str});
            } else {
                this.full_name = str;
            }
        }

        public void setId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "223705226")) {
                iSurgeon.surgeon$dispatch("223705226", new Object[]{this, str});
            } else {
                this.id = str;
            }
        }

        public void setProfile_picture(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-862676079")) {
                iSurgeon.surgeon$dispatch("-862676079", new Object[]{this, str});
            } else {
                this.profile_picture = str;
            }
        }

        public void setUsername(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1570438353")) {
                iSurgeon.surgeon$dispatch("-1570438353", new Object[]{this, str});
            } else {
                this.username = str;
            }
        }
    }

    public String getAccess_token() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1173961258") ? (String) iSurgeon.surgeon$dispatch("-1173961258", new Object[]{this}) : this.access_token;
    }

    public User getUser() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "18664502") ? (User) iSurgeon.surgeon$dispatch("18664502", new Object[]{this}) : this.user;
    }

    public void setAccess_token(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1635179576")) {
            iSurgeon.surgeon$dispatch("-1635179576", new Object[]{this, str});
        } else {
            this.access_token = str;
        }
    }

    public void setUser(User user) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557507512")) {
            iSurgeon.surgeon$dispatch("1557507512", new Object[]{this, user});
        } else {
            this.user = user;
        }
    }
}
