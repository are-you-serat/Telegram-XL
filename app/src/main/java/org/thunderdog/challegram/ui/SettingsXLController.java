/*
 * This file is a part of Telegram XL.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package org.thunderdog.challegram.ui;

import android.content.Context;
import android.view.View;

import androidx.annotation.IdRes;

import org.thunderdog.challegram.R;
import org.thunderdog.challegram.component.base.SettingView;
import org.thunderdog.challegram.core.Lang;
import org.thunderdog.challegram.telegram.Tdlib;
import org.thunderdog.challegram.telegram.TdlibSettingsManager;
import org.thunderdog.challegram.telegram.TdlibUi;
import org.thunderdog.challegram.v.CustomRecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SettingsXLController extends RecyclerViewController<Void> implements View.OnClickListener {
  private static final String CLIENT_CHANNEL_URL = "https://t.me/telega_xl";

  private SettingsAdapter adapter;

  public SettingsXLController (Context context, Tdlib tdlib) {
    super(context, tdlib);
  }

  @Override
  public int getId () {
    return R.id.controller_xlSettings;
  }

  @Override
  public CharSequence getName () {
    return Lang.getString(R.string.XlSettings);
  }

  @Override
  protected void onCreateView (Context context, CustomRecyclerView recyclerView) {
    adapter = new SettingsAdapter(this) {
      @Override
      protected void setValuedSetting (ListItem item, SettingView view, boolean isUpdate) {
        TdlibSettingsManager settings = tdlib.settings();
        @IdRes int id = item.getId();
        if (id == R.id.btn_xlGhostMode) {
          view.getToggler().setRadioEnabled(settings.isGhostModeEnabled(), isUpdate);
        } else if (id == R.id.btn_xlGhostTyping) {
          view.getToggler().setRadioEnabled(settings.isGhostTypingEnabled(), isUpdate);
        } else if (id == R.id.btn_xlGhostOnline) {
          view.getToggler().setRadioEnabled(settings.isGhostOnlineEnabled(), isUpdate);
        } else if (id == R.id.btn_xlGhostInstantOffline) {
          view.getToggler().setRadioEnabled(settings.isGhostInstantOfflineEnabled(), isUpdate);
        } else if (id == R.id.btn_xlGhostReadReceipts) {
          view.getToggler().setRadioEnabled(settings.isGhostReadReceiptsEnabled(), isUpdate);
        }
      }
    };

    List<ListItem> items = new ArrayList<>();
    items.add(new ListItem(ListItem.TYPE_HEADER_PADDED, 0, 0, R.string.XlGhostSection));
    items.add(new ListItem(ListItem.TYPE_SHADOW_TOP));
    items.add(new ListItem(ListItem.TYPE_RADIO_SETTING, R.id.btn_xlGhostMode, R.drawable.baseline_xl_24, R.string.XlGhostMode));
    items.add(new ListItem(ListItem.TYPE_RADIO_SETTING, R.id.btn_xlGhostTyping, 0, R.string.XlGhostTyping));
    items.add(new ListItem(ListItem.TYPE_RADIO_SETTING, R.id.btn_xlGhostOnline, 0, R.string.XlGhostOnline));
    items.add(new ListItem(ListItem.TYPE_RADIO_SETTING, R.id.btn_xlGhostInstantOffline, 0, R.string.XlGhostInstantOffline));
    items.add(new ListItem(ListItem.TYPE_RADIO_SETTING, R.id.btn_xlGhostReadReceipts, 0, R.string.XlGhostReadReceipts));
    items.add(new ListItem(ListItem.TYPE_SHADOW_BOTTOM));
    items.add(new ListItem(ListItem.TYPE_DESCRIPTION, 0, 0, R.string.XlGhostDescription));

    items.add(new ListItem(ListItem.TYPE_HEADER, 0, 0, R.string.XlAboutSection));
    items.add(new ListItem(ListItem.TYPE_SHADOW_TOP));
    items.add(new ListItem(ListItem.TYPE_SETTING, R.id.btn_xlChannel, R.drawable.baseline_telegram_24, R.string.XlTelegramChannel));
    items.add(new ListItem(ListItem.TYPE_SHADOW_BOTTOM));
    items.add(new ListItem(ListItem.TYPE_DESCRIPTION, 0, 0, CLIENT_CHANNEL_URL, false));

    adapter.setItems(items, false);
    recyclerView.setAdapter(adapter);
  }

  @Override
  public void onClick (View v) {
    @IdRes int id = v.getId();
    TdlibSettingsManager settings = tdlib.settings();
    if (id == R.id.btn_xlGhostMode) {
      settings.setGhostModeEnabled(adapter.toggleView(v));
    } else if (id == R.id.btn_xlGhostTyping) {
      settings.setGhostTypingEnabled(adapter.toggleView(v));
    } else if (id == R.id.btn_xlGhostOnline) {
      settings.setGhostOnlineEnabled(adapter.toggleView(v));
    } else if (id == R.id.btn_xlGhostInstantOffline) {
      settings.setGhostInstantOfflineEnabled(adapter.toggleView(v));
    } else if (id == R.id.btn_xlGhostReadReceipts) {
      settings.setGhostReadReceiptsEnabled(adapter.toggleView(v));
    } else if (id == R.id.btn_xlChannel) {
      tdlib.ui().openUrl(this, CLIENT_CHANNEL_URL, new TdlibUi.UrlOpenParameters().disableInstantView());
    }
  }
}
