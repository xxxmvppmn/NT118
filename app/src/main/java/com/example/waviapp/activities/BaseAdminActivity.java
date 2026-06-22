package com.example.waviapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import com.example.waviapp.managers.UserSessionManager;
import com.example.waviapp.models.TaiKhoan;

public abstract class BaseAdminActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Không check ở đây vì UserSessionManager có thể chưa load xong
        // Check sẽ được thực hiện ở onResume sau khi Activity đã khởi tạo xong
    }

    @Override
    protected void onResume() {
        super.onResume();
        checkAdminAccess();
    }

    private void checkAdminAccess() {
        TaiKhoan user = UserSessionManager.getInstance().getUserData();
        if (user == null || user.getVaiTro() == null || !"Admin".equalsIgnoreCase(user.getVaiTro()) || user.isLocked()) {
            Toast.makeText(this, "Truy cập bị từ chối. Bạn không có quyền Admin!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, com.example.waviapp.activities.LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        }
    }
}
