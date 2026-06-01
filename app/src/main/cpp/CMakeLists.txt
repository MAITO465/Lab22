cmake_minimum_required(VERSION 3.22.1)

project("maitolab22jni")

add_library(
        maito-native-lib
        SHARED
        maito-native-lib.cpp)

find_library(
        log-lib
        log)

target_link_libraries(
        maito-native-lib
        ${log-lib})
