package com.abdofayez1.zekeerstats;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/**
 * A pull-to-refresh container that only reacts when the WebView is already at the top,
 * so scrolling the page does not start a refresh by accident.
 */
public class PullToRefresh extends SwipeRefreshLayout {

    private WebView target;

    public PullToRefresh(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setTarget(WebView webView) {
        this.target = webView;
    }

    @Override
    public boolean canChildScrollUp() {
        return target != null && target.canScrollVertically(-1);
    }
}

