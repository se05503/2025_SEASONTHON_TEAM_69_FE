package com.example.cameraemotiondiary.view

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.UserViewModel
import com.example.cameraemotiondiary.databinding.FragmentLoginBinding
import com.example.cameraemotiondiary.model.LoginRequest
import com.example.cameraemotiondiary.model.LoginResponse
import com.example.cameraemotiondiary.network.RetrofitInstance
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.kakao.sdk.auth.model.OAuthToken
import com.kakao.sdk.common.model.ClientError
import com.kakao.sdk.common.model.ClientErrorCause
import com.kakao.sdk.user.UserApiClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginFragment : Fragment(R.layout.fragment_login) {

    private lateinit var binding: FragmentLoginBinding
    private val userViewModel: UserViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentLoginBinding.bind(view)
        requireActivity().findViewById<BottomNavigationView>(R.id.bottom_navigation_view).isVisible = false
        binding.ivLoginKakao.setOnClickListener {
            val callback: (OAuthToken?, Throwable?) -> Unit = { token, error ->
                if (error != null) {
                    Log.e("error", "카카오계정으로 로그인 실패", error)
                } else if (token != null) {
                    Log.e("error", "카카오계정으로 로그인 성공 ${token.accessToken}")
                    Toast.makeText(requireContext(), "${token.accessToken}", Toast.LENGTH_SHORT).show()
                }
            }

            if (UserApiClient.instance.isKakaoTalkLoginAvailable(requireContext())) {
                UserApiClient.instance.loginWithKakaoTalk(requireContext()) { token, error ->
                    if (error != null) {
                        Log.e("error", "카카오톡으로 로그인 실패", error)
                        if (error is ClientError && error.reason == ClientErrorCause.Cancelled) {
                            return@loginWithKakaoTalk
                        }
                        UserApiClient.instance.loginWithKakaoAccount(
                            requireContext(),
                            callback = callback
                        )
                    } else if (token != null) {
                        Log.e("error", "카카오톡으로 로그인 성공 ${token.accessToken}")
                        RetrofitInstance.networkService.requestUserLogin(
                            LoginRequest(accessToken = token.accessToken)
                        ).enqueue(object: Callback<LoginResponse> {
                            override fun onResponse(
                                p0: Call<LoginResponse?>,
                                p1: Response<LoginResponse?>
                            ) {
                                if(p1.isSuccessful) {
                                    Toast.makeText(context, "로그인이 성공했습니다!", Toast.LENGTH_SHORT).show()
                                    val response = p1.body()
                                    val userNickname = response?.user?.nickname
                                    val userId = response?.user?.id
                                    userViewModel.userNickname = userNickname
                                    userViewModel.userId = userId
                                    findNavController().navigate(R.id.action_loginFragment_to_navigation_today_diary)
                                }
                            }

                            override fun onFailure(
                                p0: Call<LoginResponse?>,
                                p1: Throwable
                            ) {
                                Log.e("ERROR", p1.message!!)
                                Toast.makeText(context, "로그인이 실패했습니다!", Toast.LENGTH_SHORT).show()
                            }

                        })
                    }
                }
            } else {
                UserApiClient.instance.loginWithKakaoAccount(requireContext(), callback = callback)
            }
        }
    }
}