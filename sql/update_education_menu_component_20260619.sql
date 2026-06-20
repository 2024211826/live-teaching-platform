-- 后台教育管理页面目录分组后，已有数据库需要执行本脚本同步菜单组件路径。
-- 如果是全新导入 sql/edu_live_platform.sql，则不需要额外执行本脚本。

update sys_menu set component = 'education/user/student/index' where menu_id = 2001;
update sys_menu set component = 'education/user/teacher/index' where menu_id = 2002;
update sys_menu set component = 'education/live/liveRoom/index' where menu_id = 2005;
update sys_menu set component = 'education/course/chapter/index' where menu_id = 2060;
update sys_menu set component = 'education/course/lesson/index' where menu_id = 2061;
update sys_menu set component = 'education/course/studyRecord/index' where menu_id = 2062;
update sys_menu set component = 'education/user/comment/index' where menu_id = 2063;
update sys_menu set component = 'education/user/favorite/index' where menu_id = 2064;
update sys_menu set component = 'education/classroom/booking/index' where menu_id = 2065;
update sys_menu set component = 'education/live/liveRecord/index' where menu_id = 2066;
update sys_menu set component = 'education/live/replay/index' where menu_id = 2069;
update sys_menu set component = 'education/course/video/index' where menu_id = 2180;
update sys_menu set component = 'education/course/videoUpload/index' where menu_id = 2181;
update sys_menu set component = 'education/course/videoWatch/index' where menu_id = 2182;
update sys_menu set component = 'education/live/liveChat/index' where menu_id = 2200;
update sys_menu set component = 'education/live/liveMute/index' where menu_id = 2201;
update sys_menu set component = 'education/course/material/index' where menu_id = 2220;
update sys_menu set component = 'education/resource/homework/index' where menu_id = 2221;
update sys_menu set component = 'education/resource/homeworkSubmit/index' where menu_id = 2222;
update sys_menu set component = 'education/resource/exam/index' where menu_id = 2223;
update sys_menu set component = 'education/resource/examQuestion/index' where menu_id = 2224;
update sys_menu set component = 'education/resource/examSubmit/index' where menu_id = 2225;
