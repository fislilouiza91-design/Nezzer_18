package com.aliexpress.component.countrypicker;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.preview.MultiImagePreviewActivity;
import com.aliexpress.framework.base.AEBasicFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SelectionFragment extends AEBasicFragment implements AdapterView.OnItemClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ListView a;
    public ListSelectView b;
    public boolean c = false;
    public String d;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1979112858")) {
                iSurgeon.surgeon$dispatch("1979112858", new Object[]{this});
            } else {
                SelectionFragment.this.a.setItemChecked(this.a, true);
            }
        }
    }

    public interface b {
        void onSelectionSelected(int i);
    }

    public final void E2(ListSelectView listSelectView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "791347615")) {
            iSurgeon.surgeon$dispatch("791347615", new Object[]{this, listSelectView});
        } else {
            this.b = listSelectView;
        }
    }

    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "102456345") ? (String) iSurgeon.surgeon$dispatch("102456345", new Object[]{this}) : "SelectionFragment";
    }

    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-193952083") ? (String) iSurgeon.surgeon$dispatch("-193952083", new Object[]{this}) : this.d;
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1275096135") ? ((Boolean) iSurgeon.surgeon$dispatch("1275096135", new Object[]{this})).booleanValue() : this.c;
    }

    public void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865336214")) {
            iSurgeon.surgeon$dispatch("865336214", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        if (this instanceof SelectionShipFromFragment) {
            return;
        }
        getSherlockActionBar().setTitle(getArguments().getString("title"));
        String[] stringArray = getArguments().getStringArray(MultiImagePreviewActivity.INTENT_KEY_SELECT_LIST);
        int i = getArguments().getInt("selectedIndex", -1);
        this.a.setAdapter((ListAdapter) new ArrayAdapter((Context) getActivity(), 2131559707, (Object[]) stringArray));
        this.a.setOnItemClickListener(this);
        this.a.setSelection(i);
        this.a.setItemChecked(i, true);
        if (i >= 0) {
            this.a.post(new a(i));
        }
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1420375357")) {
            iSurgeon.surgeon$dispatch("1420375357", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        String string = getArguments().getString("pageName");
        if (com.aliexpress.service.utils.x.c(string)) {
            return;
        }
        setPage(string);
        setNeedTrack(true);
    }

    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946183819")) {
            iSurgeon.surgeon$dispatch("1946183819", new Object[]{this, menu, menuInflater});
        } else {
            super/*androidx.fragment.app.Fragment*/.onCreateOptionsMenu(menu, menuInflater);
            menu.clear();
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925477415")) {
            return (View) iSurgeon.surgeon$dispatch("925477415", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        View viewInflate = layoutInflater.inflate(2131559343, (ViewGroup) null);
        checkFitStatusBarTranslucentPaddingOnInitView(getActivity(), viewInflate);
        ListView listView = (ListView) viewInflate.findViewById(2131364951);
        this.a = listView;
        listView.setChoiceMode(1);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950754955")) {
            iSurgeon.surgeon$dispatch("950754955", new Object[]{this, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        this.a.setSelection(i);
        ListSelectView listSelectView = this.b;
        if (listSelectView != null) {
            listSelectView.onSelectionSelected(i);
        }
        if (isSaveInstanceState() || getActivity() == null) {
            return;
        }
        getActivity().getSupportFragmentManager().P();
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "594230630")) {
            iSurgeon.surgeon$dispatch("594230630", new Object[]{this});
        } else {
            super.onResume();
        }
    }

    public final void setNeedTrack(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999055275")) {
            iSurgeon.surgeon$dispatch("-1999055275", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    public final void setPage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010304047")) {
            iSurgeon.surgeon$dispatch("-2010304047", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }
}
