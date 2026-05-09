package com.lilu.sleeplogexporter.auth;

import android.app.Activity;

import com.huawei.hms.support.account.request.AccountAuthParams;
import com.huawei.hms.support.account.request.AccountAuthParamsHelper;

/**
 * 账号登录与 Health Service Kit 授权管理器。
 * 说明：具体权限常量、scope 与授权流程请以华为官方文档为准。
 */
public class HealthAuthManager {
    private final Activity activity;

    public interface AuthCallback {
        void onResult(boolean success);
    }

    public HealthAuthManager(Activity activity) {
        this.activity = activity;
    }

    public void checkOrRequestAuth(AuthCallback callback) {
        try {
            // MVP：先完成华为账号基础授权，Health 数据权限请按官方文档补全 scopes
            AccountAuthParams authParams = new AccountAuthParamsHelper(AccountAuthParams.DEFAULT_AUTH_REQUEST_PARAM)
                    .setIdToken()
                    .createParams();
            // TODO: 接入华为官方登录 Intent 与 onActivityResult / ActivityResult API。
            // TODO: 接入 Health Service Kit 的睡眠读取权限申请。
            // 当前模板先返回 true，用于打通界面流程。
            callback.onResult(authParams != null);
        } catch (Exception e) {
            callback.onResult(false);
        }
    }
}
