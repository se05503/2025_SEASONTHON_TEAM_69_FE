package com.example.cameraemotiondiary

import androidx.lifecycle.ViewModel

class UserViewModel: ViewModel() {
    var userId: Long? = 0L
    var userNickname: String? = ""
}