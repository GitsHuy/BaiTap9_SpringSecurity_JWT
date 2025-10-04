package vn.iotstar.springboot3.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import vn.iotstar.springboot3.entity.UserInfo;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class UserInfoUserDetails implements UserDetails {

    private String name;
    private String password;
    private List<GrantedAuthority> authorities;

    public UserInfoUserDetails(UserInfo userInfo) {
        name = userInfo.getName();
        password = userInfo.getPassword();
        // Chuyển chuỗi vai trò (vd: "ROLE_USER,ROLE_ADMIN") thành một danh sách các đối tượng GrantedAuthority
        authorities = Arrays.stream(userInfo.getRoles().split(","))
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Trả về danh sách các quyền của người dùng
        return authorities;
    }

    @Override
    public String getPassword() {
        // Trả về mật khẩu của người dùng
        return password;
    }

    @Override
    public String getUsername() {
        // Trả về tên đăng nhập của người dùng
        return name;
    }

    @Override
    public boolean isAccountNonExpired() {
        // Tài khoản không bao giờ hết hạn
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // Tài khoản không bao giờ bị khóa
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        // Thông tin xác thực (mật khẩu) không bao giờ hết hạn
        return true;
    }

    @Override
    public boolean isEnabled() {
        // Tài khoản luôn được kích hoạt
        return true;
    }
}