package com.aima.smart;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(10, 8, 18);
    private final int purple = Color.rgb(174, 91, 255);
    private TextView label(String s, int size, int color) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setPadding(18, 14, 18, 14);
        return t;
    }
    private void card(LinearLayout root, String title, String value) {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(8, 8, 8, 8);
        c.setBackgroundColor(Color.rgb(27, 20, 42));
        TextView h = label(title, 14, 0xFFB98AFF);
        TextView v = label(value, 20, Color.WHITE);
        c.addView(h); c.addView(v);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 8, 0, 8); root.addView(c, p);
    }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL); root.setPadding(20, 24, 20, 20);
        root.setBackgroundColor(bg);
        TextView title = label("AIMA SMART", 28, Color.WHITE);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        root.addView(title);
        root.addView(label("爱玛车辆管理 · 车辆连接状态", 14, 0xFFB98AFF));
        card(root, "车辆状态", "尚未连接车辆");
        card(root, "电量 / 预计续航", "--%   /   -- km");
        card(root, "车辆定位", "等待车辆数据授权");
        card(root, "安全状态", "锁车状态未知");
        TextView note = label("寻车 · 灯光 · 设防", 17, purple);
        note.setGravity(Gravity.CENTER);
        root.addView(note);
        TextView disclaimer = label("当前为界面演示版。尚未接入爱玛官方车辆接口，状态数据为占位信息，不会实际控制车辆。", 12, 0xFFAAA3B5);
        root.addView(disclaimer);
        setContentView(root);
    }
}
