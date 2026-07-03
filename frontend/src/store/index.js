import Vue from 'vue'
import Vuex from 'vuex'
import { getCurrentUser, login as loginApi, logout as logoutApi, updateProfile as updateProfileApi } from '@/api/user'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    currentUser: null,
    isLoggedIn: false
  },
  mutations: {
    SET_USER(state, user) {
      state.currentUser = user
      state.isLoggedIn = !!user
    },
    LOGOUT(state) {
      state.currentUser = null
      state.isLoggedIn = false
    }
  },
  actions: {
    async fetchCurrentUser({ commit }) {
      try {
        const data = await getCurrentUser()
        commit('SET_USER', data)
      } catch {
        commit('SET_USER', null)
      }
    },
    async login({ commit }, credentials) {
      const data = await loginApi(credentials.username, credentials.password)
      commit('SET_USER', data)
      return data
    },
    async logout({ commit }) {
      await logoutApi()
      commit('LOGOUT')
    },
    async updateUser({ commit }, profileData) {
      const data = await updateProfileApi(profileData)
      commit('SET_USER', data)
      return data
    }
  }
})
