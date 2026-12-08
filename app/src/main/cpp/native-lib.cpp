
#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_dimensity7100_app_MainActivity_nativeGetCoreStatus(
    JNIEnv* env,
    jobject
) {
    std::string status =
        "Dimensity 7100 Native Core Initialized";

    return env->NewStringUTF(status.c_str());
}
