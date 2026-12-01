package anet.channel.strategy.preset;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AEStrategyPresetIp {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f4609a = new ArrayList<String>() { // from class: anet.channel.strategy.preset.AEStrategyPresetIp.1
        {
            add("acs.aliexpress.com");
            add("recom-acs.aliexpress.com");
            add("www.aliexpress.com/ssr");
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4610b = "[{\"coutryList\":[\"DE\",\"PT\",\"DK\",\"LT\",\"LV\",\"UA\",\"HU\",\"MA\",\"DZ\",\"IE\",\"EE\",\"ZA\",\"IT\",\"ES\",\"RO\",\"NL\",\"NO\",\"BE\",\"BG\",\"FR\",\"SE\",\"GB\",\"CH\",\"GR\",\"CZ\",\"PL\",\"AT\",\"FI\",\"HR\",\"SI\",\"SK\",\"AD\",\"AL\",\"ALA\",\"AO\",\"BA\",\"BF\",\"BI\",\"BJ\",\"BQ\",\"BW\",\"CF\",\"CG\",\"CI\",\"CM\",\"CV\",\"CW\",\"DJ\",\"EAZ\",\"EG\",\"ER\",\"ET\",\"FO\",\"GA\",\"GBA\",\"GGY\",\"GH\",\"GI\",\"GL\",\"GM\",\"GN\",\"GQ\",\"GW\",\"IS\",\"JEY\",\"KE\",\"KM\",\"KS\",\"LI\",\"LR\",\"LS\",\"LU\",\"LY\",\"MC\",\"MG\",\"MK\",\"ML\",\"MNE\",\"MR\",\"MT\",\"MU\",\"MW\",\"MZ\",\"NA\",\"NE\",\"NG\",\"RE\",\"RW\",\"SC\",\"SGS\",\"SL\",\"SM\",\"SN\",\"SO\",\"SRB\",\"SS\",\"ST\",\"SX\",\"SZ\",\"TD\",\"TG\",\"TN\",\"TZ\",\"UG\",\"UK\",\"VA\",\"YT\",\"ZM\",\"ZW\",\"AX\",\"GG\",\"GS\",\"JE\",\"ME\",\"RS\"],\"regionDomain\":\"eu-acs.aliexpress.com\"},{\"coutryList\":[\"HK\",\"ID\",\"IL\",\"IN\",\"VN\",\"RU\",\"JP\",\"SA\",\"SG\",\"BY\",\"KR\",\"TH\",\"PH\",\"PK\",\"DEFAULT\",\"TR\",\"LK\",\"AE\",\"AF\",\"AM\",\"AZ\",\"BD\",\"BH\",\"BLM\",\"BN\",\"BT\",\"CC\",\"CX\",\"CY\",\"GE\",\"IQ\",\"JO\",\"KG\",\"KH\",\"KW\",\"KZ\",\"LA\",\"LB\",\"MD\",\"MM\",\"MN\",\"MO\",\"MV\",\"MY\",\"NP\",\"OM\",\"PG\",\"PS\",\"QA\",\"TJ\",\"TLS\",\"TM\",\"TW\",\"UZ\",\"YE\",\"BL\",\"TL\"],\"regionDomain\":\"sg-acs.aliexpress.com\"},{\"coutryList\":[\"US\",\"MX\",\"AR\",\"AU\",\"NZ\",\"BR\",\"CA\",\"CL\",\"CO\",\"PE\",\"AG\",\"AI\",\"AN\",\"AS\",\"AW\",\"BB\",\"BM\",\"BO\",\"BS\",\"BZ\",\"CK\",\"CR\",\"DM\",\"DO\",\"EC\",\"FJ\",\"FK\",\"FM\",\"GD\",\"GF\",\"GP\",\"GT\",\"GU\",\"GY\",\"HN\",\"HT\",\"JM\",\"KI\",\"KN\",\"KY\",\"LC\",\"MAF\",\"MH\",\"MP\",\"MQ\",\"MS\",\"NC\",\"NF\",\"NI\",\"NR\",\"NU\",\"PA\",\"PF\",\"PM\",\"PR\",\"PW\",\"PY\",\"SB\",\"SR\",\"SV\",\"TC\",\"TO\",\"TT\",\"TV\",\"UY\",\"VC\",\"VE\",\"VG\",\"VI\",\"VU\",\"WF\",\"WS\",\"MF\"],\"regionDomain\":\"use-acs.aliexpress.com\"},{\"coutryList\":[\"CN\"],\"regionDomain\":\"hz-acs.aliexpress.com\"}]";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4611c = "[{\"regionDomain\":\"use-acs.aliexpress.com\",\"ips\":[\"47.246.136.111\",\"47.246.136.70\",\"47.246.136.88\",\"47.246.136.93\",\"47.246.131.230\",\"47.246.136.205\",\"47.246.137.134\",\"47.246.137.217\"]},{\"regionDomain\":\"hz-acs.aliexpress.com\",\"ips\":[\"203.119.212.28\",\"203.119.212.39\",\"203.119.213.126\",\"203.119.213.167\",\"203.119.213.229\",\"203.119.213.248\",\"203.119.213.251\",\"203.119.213.31\"]},{\"regionDomain\":\"eu-acs.aliexpress.com\",\"ips\":[\"47.89.80.128\",\"47.89.80.140\",\"47.89.80.203\",\"47.89.80.241\",\"47.89.80.107\",\"47.89.80.11\",\"47.89.80.193\",\"47.89.80.198\"]},{\"regionDomain\":\"sg-acs.aliexpress.com\",\"ips\":[\"47.246.72.101\",\"47.246.72.132\",\"47.246.72.150\",\"47.246.72.172\",\"47.246.72.174\",\"47.246.72.179\",\"47.246.72.192\",\"47.246.72.199\"]}]";

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2145403879") ? (String) iSurgeon.surgeon$dispatch("-2145403879", new Object[]{this}) : this.f4610b;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "874981314") ? (String) iSurgeon.surgeon$dispatch("874981314", new Object[]{this}) : this.f4611c;
    }

    public final List<String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1729095080") ? (List) iSurgeon.surgeon$dispatch("1729095080", new Object[]{this}) : this.f4609a;
    }
}
