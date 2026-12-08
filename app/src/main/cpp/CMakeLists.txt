
cmake_minimum_required(VERSION 3.22.1)

project(dimensity_core)

add_library(
    dimensity_core
    SHARED
    native-lib.cpp
)

find_library(
    log-lib
    log
)

target_link_libraries(
    dimensity_core
    ${log-lib}
)
