package com.aliexpress.framework.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MemberProfile {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String activeMessage;
    public List<AddressList> addressList;
    public String aeRewardLevel;
    public String aeRewardPageLink;
    public String birthDay;
    public String birthMonth;
    public String birthYear;
    public boolean canUpdateBirth;
    public String country;
    public String email;
    public EmailAddContent emailAddContent;
    public EmailUnVerified emailUnVerifiedContent;
    public String evaluationLevel;
    public String firstName;
    public String gender;
    public String lastName;
    public String loginMobile;
    public String memberId;
    public String newAeRewardLevel;
    public String nickName;
    public String personBio;
    public String portraitPath;
    public String portraitPathErrorMSG;
    public String tagIds;
    public String tagNames;
    public String totalScore;
    public Integer vipLevel;
    public VirtualEmailContent virtualEmailContent;

    public static class EmailAddContent implements Serializable {
        public String emailAddBody;
        public String emailAddTitle;
    }

    public static class EmailUnVerified implements Serializable {
        public String VerifyUrl;
        public String VerifyUrlTitle;
        public String body;
    }

    public static class VirtualEmailContent implements Serializable {
        public String virtualEmailUrl;
    }

    public boolean isNewMember() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161955170")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-161955170", new Object[]{this})).booleanValue();
        }
        String str = this.aeRewardLevel;
        return str != null && str.equalsIgnoreCase("A0");
    }
}
