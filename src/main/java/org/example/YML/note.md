yml:与property一样，都是配置文件
语法：#表示注解
    k: v
    大小写敏感
    缩进表示层级
    字符串不用引号，单引号双引号表示转义，不转义

加了configurationproperties（prefix = “”）会自动装配

不加configurationproperties，也会扫描yml文件中配置，但是不会绑定配置值，即不可赋值