package com.aliexpress.module.widget.service.bean;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d20.c;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SearchResponse implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String appIcon;
    private String bizId;
    private BusinessObjectsDTO businessObjects;
    private String nextRefreshTimeMillis;

    public static class BusinessObjectsDTO implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private ImageSearchEntryDto imageSearchEntry;
        private List<SearchDiscoveryItemDto> searchDiscoveryEntry;
        private List<SearchShadingItemDto> searchShadingEntry;

        public ImageSearchEntryDto getImageSearchEntry() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1957716119") ? (ImageSearchEntryDto) iSurgeon.surgeon$dispatch("-1957716119", new Object[]{this}) : this.imageSearchEntry;
        }

        public List<SearchDiscoveryItemDto> getSearchDiscoveryEntry() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1994183817") ? (List) iSurgeon.surgeon$dispatch("1994183817", new Object[]{this}) : this.searchDiscoveryEntry;
        }

        public List<SearchShadingItemDto> getSearchShadingEntry() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-981813617") ? (List) iSurgeon.surgeon$dispatch("-981813617", new Object[]{this}) : this.searchShadingEntry;
        }

        public void setImageSearchEntry(ImageSearchEntryDto imageSearchEntryDto) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-926642279")) {
                iSurgeon.surgeon$dispatch("-926642279", new Object[]{this, imageSearchEntryDto});
            } else {
                this.imageSearchEntry = imageSearchEntryDto;
            }
        }

        public void setSearchDiscoveryEntry(List<SearchDiscoveryItemDto> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1741270941")) {
                iSurgeon.surgeon$dispatch("-1741270941", new Object[]{this, list});
            } else {
                this.searchDiscoveryEntry = list;
            }
        }

        public void setSearchShadingEntry(List<SearchShadingItemDto> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-637699043")) {
                iSurgeon.surgeon$dispatch("-637699043", new Object[]{this, list});
            } else {
                this.searchShadingEntry = list;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-464659616")) {
                return (String) iSurgeon.surgeon$dispatch("-464659616", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("BusinessObjectsDTO{imageSearchEntry=");
            sb2.append(this.imageSearchEntry);
            sb2.append(", searchDiscoveryEntry=");
            sb2.append(this.searchDiscoveryEntry);
            sb2.append(", searchShadingEntry=");
            return c.a(sb2, this.searchShadingEntry, '}');
        }
    }

    public static class ImageItemDto implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String height;
        private String position;
        private String url;
        private String width;

        public String getHeight() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "956807929") ? (String) iSurgeon.surgeon$dispatch("956807929", new Object[]{this}) : this.height;
        }

        public String getPosition() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "163145787") ? (String) iSurgeon.surgeon$dispatch("163145787", new Object[]{this}) : this.position;
        }

        public String getUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-501260909") ? (String) iSurgeon.surgeon$dispatch("-501260909", new Object[]{this}) : this.url;
        }

        public String getWidth() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2092802602") ? (String) iSurgeon.surgeon$dispatch("2092802602", new Object[]{this}) : this.width;
        }

        public void setHeight(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1798817275")) {
                iSurgeon.surgeon$dispatch("-1798817275", new Object[]{this, str});
            } else {
                this.height = str;
            }
        }

        public void setPosition(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "880224259")) {
                iSurgeon.surgeon$dispatch("880224259", new Object[]{this, str});
            } else {
                this.position = str;
            }
        }

        public void setUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1235638205")) {
                iSurgeon.surgeon$dispatch("-1235638205", new Object[]{this, str});
            } else {
                this.url = str;
            }
        }

        public void setWidth(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1351228532")) {
                iSurgeon.surgeon$dispatch("-1351228532", new Object[]{this, str});
            } else {
                this.width = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-867870074")) {
                return (String) iSurgeon.surgeon$dispatch("-867870074", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ImageItemDto{height='");
            sb2.append(this.height);
            sb2.append("', position='");
            sb2.append(this.position);
            sb2.append("', url='");
            sb2.append(this.url);
            sb2.append("', width='");
            return a0.b(sb2, this.width, "'}");
        }
    }

    public static class ImageSearchEntryDto implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String darkIcon;
        private String lightIcon;
        private String searchAction;
        private String title;

        public String getDarkIcon() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1127947364") ? (String) iSurgeon.surgeon$dispatch("-1127947364", new Object[]{this}) : this.darkIcon;
        }

        public String getLightIcon() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1334600456") ? (String) iSurgeon.surgeon$dispatch("-1334600456", new Object[]{this}) : this.lightIcon;
        }

        public String getSearchAction() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "412492299") ? (String) iSurgeon.surgeon$dispatch("412492299", new Object[]{this}) : this.searchAction;
        }

        public String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "327783713") ? (String) iSurgeon.surgeon$dispatch("327783713", new Object[]{this}) : this.title;
        }

        public void setDarkIcon(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-488957758")) {
                iSurgeon.surgeon$dispatch("-488957758", new Object[]{this, str});
            } else {
                this.darkIcon = str;
            }
        }

        public void setLightIcon(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-388146050")) {
                iSurgeon.surgeon$dispatch("-388146050", new Object[]{this, str});
            } else {
                this.lightIcon = str;
            }
        }

        public void setSearchAction(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "300240435")) {
                iSurgeon.surgeon$dispatch("300240435", new Object[]{this, str});
            } else {
                this.searchAction = str;
            }
        }

        public void setTitle(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-232239243")) {
                iSurgeon.surgeon$dispatch("-232239243", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1501473301")) {
                return (String) iSurgeon.surgeon$dispatch("-1501473301", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ImageSearchEntryDto{darkIcon='");
            sb2.append(this.darkIcon);
            sb2.append("', lightIcon='");
            sb2.append(this.lightIcon);
            sb2.append("', searchAction='");
            sb2.append(this.searchAction);
            sb2.append("', title='");
            return a0.b(sb2, this.title, "'}");
        }
    }

    public static class SearchDiscoveryItemDto implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String query;
        private String searchAction;

        public String getQuery() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1148773503") ? (String) iSurgeon.surgeon$dispatch("1148773503", new Object[]{this}) : this.query;
        }

        public String getSearchAction() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1306519901") ? (String) iSurgeon.surgeon$dispatch("1306519901", new Object[]{this}) : this.searchAction;
        }

        public void setQuery(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-551359529")) {
                iSurgeon.surgeon$dispatch("-551359529", new Object[]{this, str});
            } else {
                this.query = str;
            }
        }

        public void setSearchAction(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2049674975")) {
                iSurgeon.surgeon$dispatch("-2049674975", new Object[]{this, str});
            } else {
                this.searchAction = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-910080295")) {
                return (String) iSurgeon.surgeon$dispatch("-910080295", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("SearchDiscoveryItemDto{query='");
            sb2.append(this.query);
            sb2.append("', searchAction='");
            return a0.b(sb2, this.searchAction, "'}");
        }
    }

    public static class SearchShadingItemDto implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private ImageItemDto image;
        private String query;
        private String searchAction;

        public ImageItemDto getImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1615712699") ? (ImageItemDto) iSurgeon.surgeon$dispatch("1615712699", new Object[]{this}) : this.image;
        }

        public String getQuery() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1212466181") ? (String) iSurgeon.surgeon$dispatch("1212466181", new Object[]{this}) : this.query;
        }

        public String getSearchAction() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "94938903") ? (String) iSurgeon.surgeon$dispatch("94938903", new Object[]{this}) : this.searchAction;
        }

        public void setImage(ImageItemDto imageItemDto) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1804012561")) {
                iSurgeon.surgeon$dispatch("-1804012561", new Object[]{this, imageItemDto});
            } else {
                this.image = imageItemDto;
            }
        }

        public void setQuery(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1423113489")) {
                iSurgeon.surgeon$dispatch("1423113489", new Object[]{this, str});
            } else {
                this.query = str;
            }
        }

        public void setSearchAction(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-953980249")) {
                iSurgeon.surgeon$dispatch("-953980249", new Object[]{this, str});
            } else {
                this.searchAction = str;
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-846387617")) {
                return (String) iSurgeon.surgeon$dispatch("-846387617", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("SearchShadingItemDto{image=");
            sb2.append(this.image);
            sb2.append(", query='");
            sb2.append(this.query);
            sb2.append("', searchAction='");
            return a0.b(sb2, this.searchAction, "'}");
        }
    }

    public String getAppIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1930098505") ? (String) iSurgeon.surgeon$dispatch("-1930098505", new Object[]{this}) : this.appIcon;
    }

    public String getBizId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1981139317") ? (String) iSurgeon.surgeon$dispatch("-1981139317", new Object[]{this}) : this.bizId;
    }

    public BusinessObjectsDTO getBusinessObjects() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-336456472") ? (BusinessObjectsDTO) iSurgeon.surgeon$dispatch("-336456472", new Object[]{this}) : this.businessObjects;
    }

    public String getNextRefreshTimeMillis() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-500315528") ? (String) iSurgeon.surgeon$dispatch("-500315528", new Object[]{this}) : this.nextRefreshTimeMillis;
    }

    public void setAppIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319765089")) {
            iSurgeon.surgeon$dispatch("-1319765089", new Object[]{this, str});
        } else {
            this.appIcon = str;
        }
    }

    public void setBizId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205590859")) {
            iSurgeon.surgeon$dispatch("1205590859", new Object[]{this, str});
        } else {
            this.bizId = str;
        }
    }

    public void setBusinessObjects(BusinessObjectsDTO businessObjectsDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589468334")) {
            iSurgeon.surgeon$dispatch("589468334", new Object[]{this, businessObjectsDTO});
        } else {
            this.businessObjects = businessObjectsDTO;
        }
    }

    public void setNextRefreshTimeMillis(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205153022")) {
            iSurgeon.surgeon$dispatch("1205153022", new Object[]{this, str});
        } else {
            this.nextRefreshTimeMillis = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "469713695")) {
            return (String) iSurgeon.surgeon$dispatch("469713695", new Object[]{this});
        }
        return "SearchResponse{appIcon='" + this.appIcon + "', bizId='" + this.bizId + "', nextRefreshTimeMillis='" + this.nextRefreshTimeMillis + "', businessObjects=" + this.businessObjects + '}';
    }
}
