package com.futuredarkroom.app;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;

public class NoNetworkAnimationView extends View {

    private Paint wifiPaint;
    private Paint wifiStrokePaint;
    private Paint slashPaint;
    private Paint dotPaint;
    private Paint textPaint;
    private Paint glowPaint;

    private float animProgress = 0f;
    private float dotAnimProgress = 0f;
    private float pulseProgress = 0f;
    private ValueAnimator mainAnimator;
    private ValueAnimator dotAnimator;
    private ValueAnimator pulseAnimator;
    private boolean isAnimating = false;

    private int centerX, centerY;
    private float wifiSize;

    public NoNetworkAnimationView(Context context) {
        super(context);
        init();
    }

    public NoNetworkAnimationView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public NoNetworkAnimationView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        // WiFi信号弧线画笔
        wifiPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        wifiPaint.setStyle(Paint.Style.STROKE);
        wifiPaint.setStrokeCap(Paint.Cap.ROUND);
        wifiPaint.setColor(Color.parseColor("#B0BEC5"));

        // WiFi描边画笔
        wifiStrokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        wifiStrokePaint.setStyle(Paint.Style.STROKE);
        wifiStrokePaint.setStrokeCap(Paint.Cap.ROUND);
        wifiStrokePaint.setColor(Color.parseColor("#90A4AE"));

        // 斜线画笔（表示无网络）
        slashPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        slashPaint.setStyle(Paint.Style.STROKE);
        slashPaint.setStrokeCap(Paint.Cap.ROUND);
        slashPaint.setColor(Color.parseColor("#EF5350"));

        // 圆点画笔
        dotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        dotPaint.setStyle(Paint.Style.FILL);
        dotPaint.setColor(Color.parseColor("#78909C"));

        // 发光效果画笔
        glowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        glowPaint.setStyle(Paint.Style.STROKE);
        glowPaint.setStrokeCap(Paint.Cap.ROUND);

        // 文字画笔
        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.parseColor("#546E7A"));
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        centerX = w / 2;
        centerY = h / 2 - 60;
        wifiSize = Math.min(w, h) * 0.25f;

        wifiPaint.setStrokeWidth(wifiSize * 0.06f);
        wifiStrokePaint.setStrokeWidth(wifiSize * 0.06f);
        slashPaint.setStrokeWidth(wifiSize * 0.08f);
        glowPaint.setStrokeWidth(wifiSize * 0.12f);
        textPaint.setTextSize(wifiSize * 0.22f);
    }

    public void startAnimation() {
        if (isAnimating) return;
        isAnimating = true;

        // 主动画 - WiFi信号出现
        mainAnimator = ValueAnimator.ofFloat(0f, 1f);
        mainAnimator.setDuration(1200);
        mainAnimator.setInterpolator(new OvershootInterpolator(0.8f));
        mainAnimator.addUpdateListener(animation -> {
            animProgress = (float) animation.getAnimatedValue();
            invalidate();
        });
        mainAnimator.start();

        // 圆点脉冲动画
        dotAnimator = ValueAnimator.ofFloat(0f, 1f);
        dotAnimator.setDuration(1500);
        dotAnimator.setRepeatCount(ValueAnimator.INFINITE);
        dotAnimator.setRepeatMode(ValueAnimator.RESTART);
        dotAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        dotAnimator.addUpdateListener(animation -> {
            dotAnimProgress = (float) animation.getAnimatedValue();
            invalidate();
        });
        dotAnimator.start();

        // 脉冲发光动画
        pulseAnimator = ValueAnimator.ofFloat(0f, 1f);
        pulseAnimator.setDuration(2000);
        pulseAnimator.setRepeatCount(ValueAnimator.INFINITE);
        pulseAnimator.setRepeatMode(ValueAnimator.RESTART);
        pulseAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        pulseAnimator.addUpdateListener(animation -> {
            pulseProgress = (float) animation.getAnimatedValue();
            invalidate();
        });
        pulseAnimator.start();
    }

    public void stopAnimation() {
        isAnimating = false;
        if (mainAnimator != null) mainAnimator.cancel();
        if (dotAnimator != null) dotAnimator.cancel();
        if (pulseAnimator != null) pulseAnimator.cancel();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float progress = Math.min(animProgress, 1f);

        // 绘制脉冲发光效果
        if (pulseProgress > 0 && isAnimating) {
            float pulseAlpha = (1f - pulseProgress) * 0.3f;
            float pulseRadius = wifiSize * 0.3f + pulseProgress * wifiSize * 0.5f;
            glowPaint.setColor(Color.argb((int)(pulseAlpha * 255), 239, 83, 80));
            glowPaint.setStrokeWidth(wifiSize * 0.04f * (1f - pulseProgress));
            canvas.drawCircle(centerX, centerY + wifiSize * 0.15f, pulseRadius, glowPaint);
        }

        // 绘制WiFi信号弧线
        float[] arcRadii = {wifiSize * 0.3f, wifiSize * 0.55f, wifiSize * 0.8f};

        for (int i = 0; i < 3; i++) {
            float arcProgress = Math.max(0f, Math.min(1f, (progress - i * 0.15f) / 0.5f));
            if (arcProgress <= 0) continue;

            float radius = arcRadii[i];
            float sweepAngle = 60f * arcProgress;
            float startAngle = 210f - sweepAngle / 2f;

            RectF arcRect = new RectF(
                    centerX - radius,
                    centerY - radius + wifiSize * 0.15f,
                    centerX + radius,
                    centerY + radius + wifiSize * 0.15f
            );

            // 渐变颜色
            int alpha = (int) (180 * arcProgress);
            wifiPaint.setColor(Color.argb(alpha, 176, 190, 197));
            wifiPaint.setPathEffect(new DashPathEffect(
                    new float[]{radius * 0.8f, radius * 0.2f},
                    (1f - arcProgress) * radius
            ));

            canvas.drawArc(arcRect, startAngle, sweepAngle * 2, false, wifiPaint);
            wifiPaint.setPathEffect(null);
        }

        // 绘制底部圆点
        float dotRadius = wifiSize * 0.06f;
        float dotScale = 1f + dotAnimProgress * 0.3f;
        float dotAlpha = 0.5f + dotAnimProgress * 0.5f;
        dotPaint.setColor(Color.argb((int)(dotAlpha * 255), 120, 144, 156));
        canvas.drawCircle(centerX, centerY + wifiSize * 0.15f, dotRadius * dotScale, dotPaint);

        // 绘制斜线（表示无连接）
        if (progress > 0.5f) {
            float slashProgress = Math.min(1f, (progress - 0.5f) / 0.5f);
            float slashLen = wifiSize * 0.9f * slashProgress;
            float slashStartX = centerX - wifiSize * 0.35f;
            float slashStartY = centerY - wifiSize * 0.35f;
            float slashEndX = slashStartX + slashLen * 0.707f;
            float slashEndY = slashStartY + slashLen * 0.707f;

            slashPaint.setColor(Color.argb((int)(255 * slashProgress), 239, 83, 80));
            canvas.drawLine(slashStartX, slashStartY, slashEndX, slashEndY, slashPaint);
        }

        // 绘制文字
        if (progress > 0.3f) {
            float textAlpha = Math.min(1f, (progress - 0.3f) / 0.4f);
            textPaint.setColor(Color.argb((int)(textAlpha * 255), 84, 110, 122));
            canvas.drawText("网络未连接", centerX, centerY + wifiSize * 1.1f, textPaint);

            if (progress > 0.6f) {
                float subAlpha = Math.min(1f, (progress - 0.6f) / 0.4f);
                Paint subTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
                subTextPaint.setColor(Color.argb((int)(subAlpha * 200), 120, 144, 156));
                subTextPaint.setTextAlign(Paint.Align.CENTER);
                subTextPaint.setTextSize(wifiSize * 0.16f);
                canvas.drawText("请连接网络后使用未来暗房", centerX, centerY + wifiSize * 1.35f, subTextPaint);
            }
        }
    }
}
