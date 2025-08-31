package com.ea.eaapp.core.app

import com.ea.eaapp.core.theme.AppTheme
import com.ea.eaapp.features.address.domain.model.AddressName
import com.ea.eaapp.features.auth.domain.model.User
import com.ea.eaapp.features.meal.domain.model.Cart
import io.paperdb.Paper
import java.util.*
import kotlin.collections.ArrayList

object AppPreferences {

    //region Clear

    fun logout() { // use when logout
        Paper.book().delete(CURRENT_USER)
        Paper.book().delete(CURRENT_PASSWORD)
        Paper.book().delete(CURRENT_EMAIL)
        Paper.book().delete(REMEMBER_ME)
        Paper.book().delete(CURRENT_ADDRESS)
        Paper.book().delete(CURRENT_ADDRESS_ID)
        Paper.book().delete(RECENT_SEARCH_RESTAURANTS)
        Paper.book().delete(RECENT_SEARCH_MARKETS)
    }

    fun clearUserData() {
        Paper.book().delete(CURRENT_USER)
        Paper.book().delete(CURRENT_PASSWORD)
        Paper.book().delete(CURRENT_EMAIL)
        Paper.book().delete(REMEMBER_ME)
        Paper.book().delete(CURRENT_COUNTRY)
        Paper.book().delete(CURRENT_ADDRESS)
        Paper.book().delete(CURRENT_ADDRESS_ID)
        Paper.book().delete(RECENT_SEARCH_RESTAURANTS)
        Paper.book().delete(RECENT_SEARCH_MARKETS)
    }

    //endregion

    //region User
    //key
    const val CURRENT_USER = "CurrentUser"
    const val CURRENT_PASSWORD = "CurrentPassword"
    const val CURRENT_EMAIL = "CurrentEmail"
    const val ACCESS_TOKEN = "AccessToken"
    const val REMEMBER_ME = "RememberMe"

    fun storeCurrentUser(user: User, password: String, isRememberMe: Boolean) {
        Paper.book().write(CURRENT_USER, user)
        if (password.isNotEmpty()) {
            Paper.book().write(CURRENT_PASSWORD, password)
        }
        Paper.book().write(REMEMBER_ME, isRememberMe)
        Paper.book().write(ACCESS_TOKEN, user.token)
    }

    fun getCurrentUser(): User? {
        return Paper.book().read(CURRENT_USER, null)
    }

    fun storeCurrentEmail(email: String) {
        Paper.book().write(CURRENT_EMAIL, email)
    }

    fun getCurrentEmail(): String? {
        return Paper.book().read(CURRENT_EMAIL, null)
    }

    fun isRememberMe(): Boolean? {
        return Paper.book().read(REMEMBER_ME, false)
    }

    fun storeCurrentPassword(password: String) {
        Paper.book().write(CURRENT_PASSWORD, password)
    }

    fun getCurrentPassword(): String? {
        return Paper.book().read(CURRENT_PASSWORD, null)
    }

    fun storeCurrentToken(token: String) {
        Paper.book().write(ACCESS_TOKEN, token)
    }

    fun getCurrentToken(): String {
        val token = Paper.book().read(ACCESS_TOKEN, "")
        return "Bearer $token"
    }

    //endregion

    //region First Use
    //key
    const val FIRST_USE = "FirstUse"

    fun setFirstUse(isFirstUse: Boolean) {
        Paper.book().write(FIRST_USE, isFirstUse)
    }

    fun isFirstUse(): Boolean? {
        return Paper.book().read(FIRST_USE, true)
    }

    //endregion

    //region Country
    //key
    const val CURRENT_COUNTRY = "CurrentCountry"

    fun storeCurrentCountry(country: String) {
        Paper.book().write(CURRENT_COUNTRY, country)
    }

    fun getCurrentCountry(): String? {
        return Paper.book().read(CURRENT_COUNTRY, null)
    }

    //endregion

    //region Address

    const val CURRENT_ADDRESS = "CurrentAddress"
    const val CURRENT_ADDRESS_ID = "CurrentAddressId"

    fun storeCurrentAddress(address: AddressName) {
        Paper.book().write(CURRENT_ADDRESS, address)
    }

    fun getCurrentAddress(): AddressName? {
        return Paper.book().read(CURRENT_ADDRESS, null)
    }

    fun storeCurrentAddressId(id: String) {
        Paper.book().write(CURRENT_ADDRESS_ID, id)
    }

    fun getCurrentAddressId(): String? {
        return Paper.book().read(CURRENT_ADDRESS_ID, "")
    }

    //endregion

    //region Recent Search

    const val RECENT_SEARCH_RESTAURANTS = "RecentSearchRestaurants"

    fun storeRecentSearchRestaurant(name: String) {
        val restaurants: ArrayList<String> = getRecentSearchRestaurants()
        if (!restaurants.contains(name)) {
            restaurants.add(name)
            Paper.book().write(RECENT_SEARCH_RESTAURANTS, restaurants)
        }
    }

    fun getRecentSearchRestaurants(): ArrayList<String> {
        return Paper.book().read(RECENT_SEARCH_RESTAURANTS, arrayListOf())!!
    }

    //region Restaurant

    //endregion

    //region Market

    const val RECENT_SEARCH_MARKETS = "RecentSearchMarkets"

    fun storeRecentSearchMarket(name: String) {
        val markets: ArrayList<String> = getRecentSearchMarkets()
        markets.add(name)
        Paper.book().write(RECENT_SEARCH_MARKETS, markets)
    }

    fun getRecentSearchMarkets(): ArrayList<String> {
        return Paper.book().read(RECENT_SEARCH_MARKETS, arrayListOf())!!
    }


    //endregion

    //endregion

    //region LanguageConfig
    //key
    const val APP_LANG = "AppLang"

    fun setLocale(lang: String) {
        Paper.book().write(APP_LANG, lang)
    }

    fun getLocale(): String {
        return when(Paper.book().read(APP_LANG, Constants.DEFAULT_SYSTEM_LOCALE_LANG)!!) {
            Constants.DEFAULT_SYSTEM_LOCALE_LANG -> {
                Locale.getDefault().language
            }
            Constants.ARABIC_LOCALE_LANG -> {
                Constants.ARABIC_LOCALE_LANG
            }
            Constants.ENGLISH_LOCALE_LANG -> {
                Constants.ENGLISH_LOCALE_LANG
            }
            else -> {
                Constants.ENGLISH_LOCALE_LANG
            }
        }
    }

    fun getSelectedLanguage(): String {
        return Paper.book().read(APP_LANG, Constants.DEFAULT_SYSTEM_LOCALE_LANG)!!
    }

    //endregion

    //region Theme

    const val APP_THEME = "AppTheme"

    fun setTheme(theme: AppTheme) {
        Paper.book().write(APP_THEME, theme)
    }

    fun getTheme(): AppTheme {
        return Paper.book().read(APP_THEME, AppTheme.Default)!!
    }

    //endregion

    //region Cart
    //key
    const val CURRENT_CART = "CurrentCart"
    fun storeCartItem(cart: Cart) {
        val items = getCartItems()
        val item = items.find {
            it.productId == cart.productId
        }
        if (items.isEmpty() || item == null) {
            items.add(cart)
        } else {
            items.forEach {
                if (it.productId == cart.productId) {
                    it.note = cart.note
                    it.quantity = cart.quantity
                }
            }
        }
        Paper.book().write(CURRENT_CART, items)
    }

    fun getCartItems(): ArrayList<Cart> {
        return Paper.book().read(CURRENT_CART, arrayListOf())!!
    }


    //endregion
}