package com.salvadorjhai.widgets;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.RecyclerView.ViewHolder;
import android.view.View;
import android.view.ViewGroup;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BA.ActivityObject;
import anywheresoftware.b4a.BA.Author;
import anywheresoftware.b4a.BA.DependsOn;
import anywheresoftware.b4a.BA.Events;
import anywheresoftware.b4a.BA.Hide;
import anywheresoftware.b4a.BA.ShortName;
import anywheresoftware.b4a.BA.Version;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.keywords.Common.DesignerCustomView;
import anywheresoftware.b4a.objects.CustomViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.collections.Map;

@ShortName("JSRecyclerView")
@Version(0.1f)
@Author("salvadorjhai")
@DependsOn(values = { "android-support-v7-recyclerview", "android-support-v4" })
@Events(values = { "onCreateViewHolder(parent as Panel, viewType As Int)",
		"onBindViewHolder(parent As Panel, position As Int)" })

@ActivityObject
public class JSRecyclerView extends ViewWrapper<RecyclerView> implements DesignerCustomView {

	private BA mBA = null;
	private String mEventName = "";
	private int itemSize = 0;

	@Override
	public void Initialize(BA ba, String eventName) {
		_initialize(ba, null, eventName);
	}

	@Override
	public void DesignerCreateView(PanelWrapper paramPanelWrapper, LabelWrapper paramLabelWrapper, Map paramMap) {
		CustomViewWrapper.replaceBaseWithView2(paramPanelWrapper, this.getObjectOrNull());
	}

	@Override
	@BA.Hide
	public void _initialize(BA ba, Object paramObject, String eventName) {
		this.mBA = ba;
		this.mEventName = eventName;

		try {
			// set recyclerview object
			RecyclerView rv = new RecyclerView(ba.context);
			this.setObject(rv);

			// set layout
			// LinearLayoutManager: It is used for displaying Vertical or Horizontal List
			// (listview)
			// GridLayoutManager: It is used for displaying the items in the form of Grids.
			// StaggeredGridLayoutManager: It is used to show the items in staggered Grid.

			LinearLayoutManager lm = new LinearLayoutManager(ba.context);
			this.getObjectOrNull().setLayoutManager(lm);

			// Inner Initialize
			super.innerInitialize(ba, eventName, true);

			// create callbacks / events
			if (eventName.length() != 0) {

			}

		} catch (Exception e) {
			BA.LogError(e.getMessage());
		}
	}

	public void setDataSource(int itemCount) {
		JSRecyclerViewAdapter data = new JSRecyclerViewAdapter();
		this.getObjectOrNull().setAdapter(data);
		this.itemSize = itemCount;
	}

	@Hide
	public class JSRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

		@Override
		public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
			// create container
			PanelWrapper parent = new PanelWrapper();
			parent.setObject(new BALayout(viewGroup.getContext()));
			parent.getObjectOrNull().setLayoutParams(new BALayout.LayoutParams(0, 0, viewGroup.getWidth(), 50));

			// send container
			String event = mEventName + "_onCreateViewHolder";
			mBA.raiseEvent(this, event.toLowerCase(BA.cul), new Object[] { parent, viewType });

			return new ViewHolder((BALayout) parent.getObjectOrNull()) {
			};
		}

		@Override
		public void onBindViewHolder(ViewHolder viewHolder, int position) {
			if ((viewHolder == null) || (viewHolder.itemView == null)) {
				return;
			}

			PanelWrapper parent = new PanelWrapper();
			parent.setObject((BALayout) viewHolder.itemView);
			String event = mEventName + "_onCreateViewHolder";
			mBA.raiseEvent(this, event.toLowerCase(BA.cul), new Object[] { parent, position });
		}

		@Override
		public int getItemCount() {
			// TODO Auto-generated method stub
			return itemSize;
		}

	}

}
