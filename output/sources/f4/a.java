package f4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.dataparser.AHEContactSpecialParamDataParser;
import com.aliexpress.component.ahe.dataparser.AHEDataParseFilterArrayByPath;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeABTest;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeGetDesignToken;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeGetSp;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeMergeDic;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeSplitByChar;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeStatusBarHeight;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeStringUtils;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeUserInfo;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeUserTrack;
import com.aliexpress.component.ahe.dataparser.AHEDataParserArithmetic;
import com.aliexpress.component.ahe.dataparser.AHEDataParserArray_intersect;
import com.aliexpress.component.ahe.dataparser.AHEDataParserArray_traverse;
import com.aliexpress.component.ahe.dataparser.AHEDataParserBuildUrl;
import com.aliexpress.component.ahe.dataparser.AHEDataParserCastToString;
import com.aliexpress.component.ahe.dataparser.AHEDataParserChunk;
import com.aliexpress.component.ahe.dataparser.AHEDataParserComputeAspectRatio;
import com.aliexpress.component.ahe.dataparser.AHEDataParserCreateJson;
import com.aliexpress.component.ahe.dataparser.AHEDataParserEnvironment;
import com.aliexpress.component.ahe.dataparser.AHEDataParserFilterArrayByKey;
import com.aliexpress.component.ahe.dataparser.AHEDataParserFormatLocalString;
import com.aliexpress.component.ahe.dataparser.AHEDataParserFormatString;
import com.aliexpress.component.ahe.dataparser.AHEDataParserFormatText;
import com.aliexpress.component.ahe.dataparser.AHEDataParserFormatTime;
import com.aliexpress.component.ahe.dataparser.AHEDataParserGetDeviceEvaluate;
import com.aliexpress.component.ahe.dataparser.AHEDataParserGetLanguage;
import com.aliexpress.component.ahe.dataparser.AHEDataParserGetLocalPriceView;
import com.aliexpress.component.ahe.dataparser.AHEDataParserJsonArrayToStr;
import com.aliexpress.component.ahe.dataparser.AHEDataParserJsonToStr;
import com.aliexpress.component.ahe.dataparser.AHEDataParserLocalString;
import com.aliexpress.component.ahe.dataparser.AHEDataParserResolveURI;
import com.aliexpress.component.ahe.dataparser.AHEDataParserSplitStr;
import com.aliexpress.component.ahe.dataparser.AHEDataParserStrConcat;
import com.aliexpress.component.ahe.dataparser.AHEDataParserSubList;
import com.aliexpress.component.ahe.dataparser.AHEDataParserTypeConversion;
import com.aliexpress.component.ahe.dataparser.AHEStrToJsonDataParser;
import com.aliexpress.component.ahe.dataparser.AHEToJSONDataParser;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f52634a;

    static {
        HashMap map = new HashMap();
        f52634a = map;
        map.put(Long.valueOf(AHEDataParserArray_intersect.DX_PARSER_ARRAY_INTERSECT), "com.aliexpress.component.ahe.dataparser.AHEDataParserArray_intersect");
        map.put(Long.valueOf(AHEDataParserAeGetSp.DX_PARSER_AEGETSP), "com.aliexpress.component.ahe.dataparser.AHEDataParserAeGetSp");
        map.put(Long.valueOf(AHEDataParserStrConcat.AHE_DATA_PARSER_STR_CONCAT), "com.aliexpress.component.ahe.dataparser.AHEDataParserStrConcat");
        map.put(Long.valueOf(AHEDataParserAeStatusBarHeight.DX_PARSER_AESTATUSBARHEIGHT), "com.aliexpress.component.ahe.dataparser.AHEDataParserAeStatusBarHeight");
        map.put(Long.valueOf(AHEDataParserResolveURI.AHE_PARSER_RESOLVE_URI), "com.aliexpress.component.ahe.dataparser.AHEDataParserResolveURI");
        map.put(Long.valueOf(AHEDataParserEnvironment.DX_PARSER_ENVIRONMENT), "com.aliexpress.component.ahe.dataparser.AHEDataParserEnvironment");
        map.put(Long.valueOf(AHEDataParserJsonArrayToStr.DX_PARSER_JSONARRAYTOSTR), "com.aliexpress.component.ahe.dataparser.AHEDataParserJsonArrayToStr");
        map.put(Long.valueOf(AHEDataParserFormatLocalString.DX_PARSER_FORMATLOCALSTRING), "com.aliexpress.component.ahe.dataparser.AHEDataParserFormatLocalString");
        map.put(Long.valueOf(AHEDataParserComputeAspectRatio.DX_PARSER_COMPUTEASPECTRATIO), "com.aliexpress.component.ahe.dataparser.AHEDataParserComputeAspectRatio");
        map.put(Long.valueOf(AHEDataParserGetLocalPriceView.DX_PARSER_GETLOCALPRICEVIEW), "com.aliexpress.component.ahe.dataparser.AHEDataParserGetLocalPriceView");
        map.put(Long.valueOf(AHEDataParserBuildUrl.DX_PARSER_BUILDURL), "com.aliexpress.component.ahe.dataparser.AHEDataParserBuildUrl");
        map.put(Long.valueOf(AHEDataParserSplitStr.DX_PARSER_SPLITSTR), "com.aliexpress.component.ahe.dataparser.AHEDataParserSplitStr");
        map.put(Long.valueOf(AHEStrToJsonDataParser.DX_PARSER_STRTOJSON), "com.aliexpress.component.ahe.dataparser.AHEStrToJsonDataParser");
        map.put(Long.valueOf(AHEDataParserJsonToStr.DX_PARSER_JSONTOSTR), "com.aliexpress.component.ahe.dataparser.AHEDataParserJsonToStr");
        map.put(Long.valueOf(AHEDataParserChunk.DX_PARSER_CHUNK), "com.aliexpress.component.ahe.dataparser.AHEDataParserChunk");
        map.put(Long.valueOf(AHEDataParserArithmetic.DX_PARSER_ARITHMETIC), "com.aliexpress.component.ahe.dataparser.AHEDataParserArithmetic");
        map.put(Long.valueOf(AHEDataParserFormatTime.DX_PARSER_FORMATTIME), "com.aliexpress.component.ahe.dataparser.AHEDataParserFormatTime");
        map.put(Long.valueOf(AHEDataParserFilterArrayByKey.DX_PARSER_FILTERARRAYBYKEY), "com.aliexpress.component.ahe.dataparser.AHEDataParserFilterArrayByKey");
        map.put(Long.valueOf(AHEDataParserGetLanguage.DX_PARSER_GETLANGUAGE), "com.aliexpress.component.ahe.dataparser.AHEDataParserGetLanguage");
        map.put(Long.valueOf(AHEDataParserAeGetDesignToken.DX_PARSER_AEGETDESIGNTOKEN), "com.aliexpress.component.ahe.dataparser.AHEDataParserAeGetDesignToken");
        map.put(Long.valueOf(AHEToJSONDataParser.AHE_PARSER_TOJSON), "com.aliexpress.component.ahe.dataparser.AHEToJSONDataParser");
        map.put(Long.valueOf(AHEDataParserCastToString.DX_PARSER_CASTTOSTRING), "com.aliexpress.component.ahe.dataparser.AHEDataParserCastToString");
        map.put(Long.valueOf(AHEDataParserTypeConversion.DX_PARSER_TYPECONVERSION), "com.aliexpress.component.ahe.dataparser.AHEDataParserTypeConversion");
        map.put(Long.valueOf(AHEDataParserFormatString.DX_PARSER_FORMATSTRING), "com.aliexpress.component.ahe.dataparser.AHEDataParserFormatString");
        map.put(Long.valueOf(AHEDataParserSubList.DX_PARSER_SUBLIST), "com.aliexpress.component.ahe.dataparser.AHEDataParserSubList");
        map.put(Long.valueOf(AHEDataParserAeStringUtils.DX_PARSER_AESTRINGUTILS), "com.aliexpress.component.ahe.dataparser.AHEDataParserAeStringUtils");
        map.put(Long.valueOf(AHEDataParserCreateJson.DX_PARSER_CREATEJSON), "com.aliexpress.component.ahe.dataparser.AHEDataParserCreateJson");
        map.put(Long.valueOf(AHEContactSpecialParamDataParser.AHE_PARSER_CONTACTSPECIALPARAM), "com.aliexpress.component.ahe.dataparser.AHEContactSpecialParamDataParser");
        map.put(Long.valueOf(AHEDataParserArray_traverse.DX_PARSER_ARRAY_TRAVERSE), "com.aliexpress.component.ahe.dataparser.AHEDataParserArray_traverse");
        map.put(Long.valueOf(AHEDataParserAeMergeDic.AHE_PARSER_AEMERGEDIC), "com.aliexpress.component.ahe.dataparser.AHEDataParserAeMergeDic");
        map.put(Long.valueOf(AHEDataParseFilterArrayByPath.AHE_DATA_PARSE_FILTER_ARRAY_BY_PATH), "com.aliexpress.component.ahe.dataparser.AHEDataParseFilterArrayByPath");
        map.put(Long.valueOf(AHEDataParserAeSplitByChar.DX_PARSER_AESPLITBYCHAR), "com.aliexpress.component.ahe.dataparser.AHEDataParserAeSplitByChar");
        map.put(Long.valueOf(AHEDataParserAeUserTrack.DX_PARSER_AEUSERTRACK), "com.aliexpress.component.ahe.dataparser.AHEDataParserAeUserTrack");
        map.put(Long.valueOf(AHEDataParserLocalString.DX_PARSER_LOCALSTRING), "com.aliexpress.component.ahe.dataparser.AHEDataParserLocalString");
        map.put(Long.valueOf(AHEDataParserAeUserInfo.DX_PARSER_AEUSERINFO), "com.aliexpress.component.ahe.dataparser.AHEDataParserAeUserInfo");
        map.put(Long.valueOf(AHEDataParserGetDeviceEvaluate.DX_PARSER_GETDEVICEEVALUATE), "com.aliexpress.component.ahe.dataparser.AHEDataParserGetDeviceEvaluate");
        map.put(Long.valueOf(AHEDataParserFormatText.DX_PARSER_FORMATTEXT), "com.aliexpress.component.ahe.dataparser.AHEDataParserFormatText");
        map.put(Long.valueOf(AHEDataParserAeABTest.DX_PARSER_AEABTEST), "com.aliexpress.component.ahe.dataparser.AHEDataParserAeABTest");
    }

    public static Map<Long, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2037615926") ? (Map) iSurgeon.surgeon$dispatch("2037615926", new Object[0]) : f52634a;
    }
}
